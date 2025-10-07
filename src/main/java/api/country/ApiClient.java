package api.country;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiClient extends BaseApi {

    public Response getCountry() {
        return given()
                .spec(REQ_SPEC_COUNTRY)
                .when()
                .get("/ListOfContinentsByName");
    }


}
