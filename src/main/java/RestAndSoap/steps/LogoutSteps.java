package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.RefreshTokenRequest;
import io.restassured.response.Response;
import lombok.Setter;

import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;


public class LogoutSteps {

    @Setter
    private ApiClient logout;

    public RefreshTokenRequest createBodyForLogOut(String refreshToken) {
        return new RefreshTokenRequest().refreshToken(refreshToken);
    }

    public Response logout(RefreshTokenRequest request) {
        return logout.authenticationV2().revokeToken()
                .body(request)
                .execute(validatedWith(shouldBeCode(200)));
    }


}
