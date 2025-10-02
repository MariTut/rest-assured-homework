package API.Pet;

import Models.Pet.Request.CreatePetRequestBody;
import io.restassured.response.Response;

import static API.Pet.BaseApi.REQ_SPEC_PET;
import static Constants.PetConstants.ENDPOINT_PET;
import static io.restassured.RestAssured.given;

public class UserApi {

    public static Response createPet(CreatePetRequestBody requestBody) {
        return given()
                .spec(REQ_SPEC_PET)
                .body(requestBody)
                .when().log().all()
                .post(ENDPOINT_PET);
    }


}
