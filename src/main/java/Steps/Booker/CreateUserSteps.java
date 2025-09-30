package Steps.Booker;

import Api.RestfulBooking.UserAPi;
import Data.models.booking.Requests.AuthUserRequestsBody;
import Data.models.booking.Responses.AuthUserResponseBody;
import io.qameta.allure.Step;

public class CreateUserSteps {

    AuthUserRequestsBody authUserRequestsBody =new AuthUserRequestsBody();


    @Step("Create auth user request body")
    public AuthUserRequestsBody createBody(){
        authUserRequestsBody.setUsername("admin");
        authUserRequestsBody.setPassword("password123");
        return authUserRequestsBody;
    }

    @Step("Authenticate user ")
    public AuthUserResponseBody authUser(AuthUserRequestsBody requestsBody) {

        return UserAPi.createUser(requestsBody)
                .then().statusCode(200)
                .log().all().extract().as(AuthUserResponseBody.class);
        //დესერეალიზაცია
    }




}