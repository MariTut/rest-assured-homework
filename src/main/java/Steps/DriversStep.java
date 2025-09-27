package Steps;

import io.restassured.response.ValidatableResponse;
import requests.DriverSpec;
import java.util.List;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;



public class DriversStep extends DriverSpec {


    public ValidatableResponse getDriverResponse() {
        return  given().spec(setupForDriver())
                .when()
                .get()
                .then()
                .statusCode(200);
    }

    public DriversStep validateSeriesEqualsTo(ValidatableResponse validatableResponse,String series) {
        validatableResponse.body("MRData.series", equalTo(series));
        return this;
    }

    public DriversStep validateSeasonEqualsTo(ValidatableResponse validatableResponse,String year) {
        validatableResponse.body("MRData.DriverTable.season", equalTo(year));
        return this;
    }


//
    public int getMRDataDriversTotal(ValidatableResponse validatableResponse) {
        return Integer.parseInt(validatableResponse.extract().path("MRData.total"));
    }

    public int getDriversListSize(ValidatableResponse validatableResponse) {
        return validatableResponse.extract().path("MRData.DriverTable.Drivers.size()");
    }

    public DriversStep validateMRDataDriverEqualsTo(ValidatableResponse validatableResponse) {
        assertThat(getDriversListSize(validatableResponse), equalTo(getMRDataDriversTotal(validatableResponse)));
        return this;
    }
//


//

    public DriversStep validateDriverFullNameBefore1990(ValidatableResponse validatableResponse, String expectedFullName) {
        validatableResponse.body(
                        "MRData.DriverTable.Drivers.find { it.dateOfBirth.substring(0,4).toInteger() < 1990 }.with { it.givenName + ' ' + it.familyName }",
                        equalTo(expectedFullName)
                );
        return this;
    }
 //

 public DriversStep validateDriversWhoBornAfter2000AtLeast(ValidatableResponse validatableResponse, int expected) {
     validatableResponse
             .body(
                     "MRData.DriverTable.Drivers.findAll { it.dateOfBirth.substring(0,4).toInteger() > 2000 }",
                     hasSize(greaterThanOrEqualTo(expected))
             );
     return this;
 }

    public DriversStep validateFrenchDriversCountEqualsTo(ValidatableResponse validatableResponse, int expected) {
        validatableResponse
                .body("MRData.DriverTable.Drivers.count { it.nationality == 'French' }", equalTo(expected));
        return this;
    }


    public List<String> getDriversByNationality(ValidatableResponse validatableResponse,String nationality) {
        return validatableResponse.extract()
                .path("MRData.DriverTable.Drivers.findAll { it.nationality == '" + nationality + "' }"
                        + ".collect { it.givenName + ' ' + it.familyName }");
    }

    public DriversStep validateDriversListInclude(ValidatableResponse validatableResponse, String nationality, String nameFragment) {
        List<String> drivers = getDriversByNationality(validatableResponse,nationality);
        assertThat(drivers, hasItem(containsString(nameFragment)));
        return this;
    }

    public DriversStep validateExistAtLeastOneDriver(ValidatableResponse validatableResponse,String nationality) {
        List<String> drivers = getDriversByNationality(validatableResponse,nationality);
        assertThat(drivers, hasSize(greaterThanOrEqualTo(1)));
        return this;
    }
}
