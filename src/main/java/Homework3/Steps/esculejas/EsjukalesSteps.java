package Homework3.Steps.esculejas;

import Homework3.Api.esculejas.UserApi;
import Homework3.models.esculajes.Requests.CreateUserRequestBody;
import Homework3.models.esculajes.Requests.LoginUserRequestBody;
import Homework3.models.esculajes.Responses.AuthUserResponseBody;
import Homework3.models.esculajes.Responses.CreateUserResponseBody;
import Homework3.models.esculajes.Responses.LoginUserResponseBody;
import com.github.javafaker.Faker;
import io.qameta.allure.Step;

import static Homework3.Utils.helper.getAccessToken;
import static Homework3.Utils.helper.saveTokensToProperties;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class EsjukalesSteps {

    Faker faker = new Faker();
    private final CreateUserRequestBody userBody = new CreateUserRequestBody();


    @Step("Create user")
    public CreateUserResponseBody createUser(CreateUserRequestBody userBody) {

        return UserApi.createUser(userBody)
                .then().statusCode(201)
                .log().all().extract().response().as(CreateUserResponseBody.class);

    }


    @Step("Create user request body")
    public CreateUserRequestBody createBody() {

        userBody.setName(faker.name().fullName());
        userBody.setEmail(faker.internet().emailAddress());
        userBody.setRole("customer");
        userBody.setPassword(faker.internet().password());
        userBody.setAvatar(faker.avatar().image());

        return userBody;
    }


    @Step("Login user")
    public EsjukalesSteps loginUser(CreateUserResponseBody passwordAndMail) {
        LoginUserRequestBody credentials = new LoginUserRequestBody();
        credentials.setEmail(passwordAndMail.email());
        credentials.setPassword(passwordAndMail.password());

        LoginUserResponseBody loginResponse = UserApi.loginUser(credentials)
                .then().statusCode(201)
                .log().all().extract().response().as(LoginUserResponseBody.class);

        saveTokensToProperties(
                loginResponse.getAccess_token(),
                loginResponse.getRefresh_token()
        );

        return this;
    }


    @Step("Authenticate user")
    public AuthUserResponseBody authUser() {
        return UserApi.authUser(getAccessToken())
                .then().statusCode(200)
                .log().all().extract().response().as(AuthUserResponseBody.class);

    }


    @Step("Validate avatar after authentication")
    public EsjukalesSteps validateAvatarAfterAuth(AuthUserResponseBody authBody) {
        assertThat(authBody.getAvatar(), is(equalTo(userBody.getAvatar())));
        return this;
    }

    @Step("Validate name after authentication")
    public EsjukalesSteps validateNameAfterAuth(AuthUserResponseBody authBody) {
        assertThat(authBody.getName(), is(equalTo(userBody.getName())));
        return this;
    }

    @Step("Validate email after authentication")
    public EsjukalesSteps validateEmailAfterAuth(AuthUserResponseBody authBody) {
        assertThat(authBody.getEmail(), is(equalTo(userBody.getEmail())));
        return this;
    }

    @Step("Validate role after authentication")
    public EsjukalesSteps validateRoleAfterAuth(AuthUserResponseBody authBody) {
        assertThat(authBody.getRole(), is(equalTo(userBody.getRole())));
        return this;
    }

    @Step("Validate password after authentication")
    public EsjukalesSteps validatePasswordAfterAuth(AuthUserResponseBody authBody) {
        assertThat(authBody.getPassword(), is(equalTo(userBody.getPassword())));
        return this;
    }


}