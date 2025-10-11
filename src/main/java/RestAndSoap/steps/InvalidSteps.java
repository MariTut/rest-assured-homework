package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.ErrorResponse;
import api_docs.model.RegisterUserRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.Setter;

import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;
import static api_docs.model.RegisterUserRequest.RoleEnum.ADMIN;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class InvalidSteps {

    @Setter
    private ApiClient AuthenticationV2Api;


    @Step("Create a registration request body with Invalid Mail")
    public RegisterUserRequest createBodyRequestForInvalidRegistration() {
        return new RegisterUserRequest()
                .email("FAKE@GMAIL.COM")
                .password("myPass123!")
                .firstname("faker.name().firstName()")
                .lastname("faker.name().lastName()")
                .role(ADMIN);
    }


    public ErrorResponse getRegistrationErrorResponse(RegisterUserRequest requestBody) {
        Response response = AuthenticationV2Api.authenticationV2()
                .register()
                .body(requestBody)
                .execute(validatedWith(shouldBeCode(502)));

        return response.as(ErrorResponse.class);
    }


    public void validateErrorResponse(ErrorResponse errorResponse) {
        assertThat(errorResponse.getError(), equalTo("SOAP Service Error"));
    }


}
