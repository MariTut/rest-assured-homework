package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.AuthenticationResponse;
import api_docs.model.RegisterUserRequest;
import io.qameta.allure.Step;
import lombok.Setter;

import static Helper.Util.mail;
import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;
import static api_docs.model.RegisterUserRequest.RoleEnum.ADMIN;

public class ValidSteps {


    @Setter
    private ApiClient AuthenticationV2Api;


    @Step("Create a registration request body with Valid Mail")
    public RegisterUserRequest createBodyRequestForValidRegistration() {
        return new RegisterUserRequest()
                .email(mail) //იგივე
                .password("myPass123!")
                .firstname("firstNamee")
                .lastname("lastNamee")
                .role(ADMIN);
    }


    public AuthenticationResponse getRegistrationResponse(RegisterUserRequest requestBody) {
        return AuthenticationV2Api.authenticationV2()
                .register()
                .body(requestBody)
                .executeAs(validatedWith(shouldBeCode(200)));

    }

}
