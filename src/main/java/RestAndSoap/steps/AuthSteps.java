package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.AuthenticationResponse;
import api_docs.model.LoginRequest;
import lombok.Setter;

import static Helper.Util.mail;
import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;

public class AuthSteps {

    @Setter
    private ApiClient authApi;


    public LoginRequest createLoginRequet() {
        return new LoginRequest()
                .email(mail)
                .password("someNew555!!");
    }

    public AuthenticationResponse getAuthResponse(LoginRequest loginRequest) {
        return authApi.authenticationV2().authenticate()
                .body(loginRequest)
                .executeAs(validatedWith(shouldBeCode(200)));

    }


}
