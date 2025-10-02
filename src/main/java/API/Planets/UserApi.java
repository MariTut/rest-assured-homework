package API.Planets;

import io.restassured.response.Response;

import static API.Planets.BasAPI.REQ_SPEC_FOR_PLANET;
import static Constants.PlanetsConstants.ENDPOINT_PLANETS;
import static io.restassured.RestAssured.given;

public class UserApi {


    public static Response getALL() {
        return given()
                .spec(REQ_SPEC_FOR_PLANET)
                .when()
                .get(ENDPOINT_PLANETS);
    }


    public static Response getPlanets(int planetSize) {
        return given()
                .spec(REQ_SPEC_FOR_PLANET)
                .when()
                .get("/" + planetSize);
    }


}
