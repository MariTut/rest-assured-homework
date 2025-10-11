package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.ErrorResponse;
import api_docs.model.RefreshTokenRequest;
import lombok.Setter;

public class RefreshTokenSteps {

    @Setter
    private ApiClient refreshTokenapi;

    public RefreshTokenRequest createBodyForRefreshToken(String refreshToken) {
        return new RefreshTokenRequest().refreshToken(refreshToken);
    }


    public ErrorResponse getRefreshtokenResponse(RefreshTokenRequest request) {
        return refreshTokenapi.authenticationV2().refreshToken()
                .body(request)
                .execute(response -> {
                    response.then().statusCode(403);
                    return response.as(ErrorResponse.class);
                });

    }


}
