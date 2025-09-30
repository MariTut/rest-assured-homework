package Api.esculejas;

import Data.models.esculajes.Requests.CreateUserRequestBody;
import Data.models.esculajes.Requests.LoginUserRequestBody;
import io.restassured.response.Response;


import static Constants.EscujalesConstants.*;
import static io.restassured.RestAssured.given;

public class UserApi extends BaseApi {



    public static Response createUser(CreateUserRequestBody user) {
        return given()
                .spec(REQ_SPEC_)
                .body(user)
                .when()
                .post(CREATE_USER_ENDPOINT);
    }



    public static Response loginUser(LoginUserRequestBody requestBodyForLogin) {
        return given()
                .spec(REQ_SPEC_)
                .body(requestBodyForLogin) //mail da pass
                .when()
                .post(LOGIN_USER_ENDPOINT);
    }


    public static Response authUser(String accessToken) {
        return given()
                .spec(REQ_SPEC_)
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get(AUTH_PROFILE_ENDPOINT);
    }


}
