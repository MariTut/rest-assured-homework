package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.AuthenticationResponse;
import api_docs.model.LoginRequest;
import lombok.Setter;

import static Helper.Util.newMail;
import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;

public class Auth2Steps {

    @Setter
    private ApiClient authApi2;


    public LoginRequest createLoginRequet2() {
        return new LoginRequest()
                .email(newMail)
                .password("someNew555!!");
    }

    public AuthenticationResponse getAuthResponse2(LoginRequest loginRequest) {
        return authApi2.authenticationV2().authenticate()
                .body(loginRequest)
                .executeAs(validatedWith(shouldBeCode(200)));

    }
}
