package Homework3.Api.Drivers;

import io.restassured.response.Response;

import static Homework3.Api.Drivers.BaseApi.REQ_SPEC_DRIVER;
import static Homework3.Constants.DriversConstants.DRIVERS_2025_ENDPOINT;
import static io.restassured.RestAssured.given;

public class UserApi {


    public static Response getDrivers() {
        return given()
                .spec(REQ_SPEC_DRIVER)
                .when()
                .get(DRIVERS_2025_ENDPOINT);
    }


}
