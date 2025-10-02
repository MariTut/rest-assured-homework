package Homework3.Steps.Drivers;


import Homework3.Api.Drivers.UserApi;
import Homework3.models.Drivers.Drivers;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import io.restassured.path.json.JsonPath;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class DriversSteps {

    Drivers drivers1 = new Drivers();
    Drivers driver2 = new Drivers();

    @Step("Get drivers from API")
    public DriversSteps getDrivers() {
        JsonPath jsonPath = UserApi.getDrivers()
                .then()
                .statusCode(200)
                .extract().jsonPath();

        drivers1 = jsonPath.getObject("MRData.DriverTable.Drivers[0]", Drivers.class);
        return this;
    }


    @Step("Create driver object to compare")
    public DriversSteps createObjectToCompare() {
        driver2.setDriverId("albon");
        driver2.setPermanentNumber("23");
        driver2.setCode("ALB");
        driver2.setUrl("http://en.wikipedia.org/wiki/Alexander_Albon");
        driver2.setGivenName("Alexander");
        driver2.setFamilyName("Albon");
        driver2.setDateOfBirth("1996-03-23");
        driver2.setNationality("Thai");
        return this;
    }


    @Step("Validate two driver objects are equal")
    public DriversSteps validateTwoObject() {
        ObjectMapper mapper = new ObjectMapper();

        JsonNode driverFromJsonPath = mapper.valueToTree(drivers1);
        JsonNode driverToCompare = mapper.valueToTree(driver2);

        assertThat(driverFromJsonPath, equalTo(driverToCompare));
        return this;
    }


}