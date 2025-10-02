package Homework3.Steps.Booker;

import Homework3.Api.RestfulBooking.UserAPi;
import Homework3.models.booking.Requests.AuthUserRequestsBody;
import Homework3.models.booking.Responses.AuthUserResponseBody;
import io.qameta.allure.Step;

public class CreateUserSteps {

    AuthUserRequestsBody authUserRequestsBody = new AuthUserRequestsBody();


    @Step("Create auth user request body")
    public AuthUserRequestsBody createBody() {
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