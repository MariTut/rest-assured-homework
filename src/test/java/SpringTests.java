import Steps.SpringSteps;
import Util.ApiSpring;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import springSecurity.invoker.ApiClient;
import springSecurity.model.*;
import java.util.List;
import static Data.Constants.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.testng.Assert.assertEquals;


public class SpringTests {

    private final ApiSpring apiSpring = new ApiSpring();
    private final SpringSteps springSteps = new SpringSteps();

    RegisterRequest requestBody;
    String accessToken;
    String refreshToken;

    @BeforeClass
    public void setUp() {
        ApiClient apiClient = apiSpring.getApiClientForSpring();
        springSteps.setApiClientForRegistration(apiClient);
        springSteps.setApiClientForAuthenticatiom(apiClient);
    }

    @Test(priority = 1, description = "Register a new user and verify the authentication response is not null")
    public void registration() {
        requestBody = springSteps.createBodyRequestForRegistration();
        AuthenticationResponse response = springSteps.getAuthenticationResponse(requestBody);
        Assert.assertNotNull(response, RESPONSE_SHOULD_NOT_BE_NULL);
    }

    @Test(priority = 2, description = "Authenticate with registered user and extract access and refresh tokens")
    public void getTokenByLogin() {
        AuthenticationRequest authenticationRequest = springSteps.getRequestBodyForAuthentification(requestBody);
        AuthenticationResponse response = springSteps.getAuthenticationResponse(authenticationRequest);

        accessToken = response.accessToken();
        refreshToken = response.refreshToken();
        List<String> roles = response.roles();

        springSteps.validateResponseContains(roles);

    }

    @Test(priority = 3, description = "Access a protected resource using the access token and verify the response message")
    public void testProtectedResourceAccess() {
        springSteps.setApiClientForResourse(apiSpring.getApiClientWithToken(accessToken));

        String message = springSteps.getStringResponse();
        assertEquals(message, ADMIN_ACCESS_MESSAGE);
    }

    @Test(priority = 4, description = "Refresh the access token using a valid refresh token and validate the new tokens")
    public void refreshTokenTest() {
        springSteps.setApiClientForRefreshToken(apiSpring.getApiClientWithRefreshToken());

        RefreshTokenRequest request = new RefreshTokenRequest()
                .refreshToken(refreshToken);

        RefreshTokenResponse response = springSteps.getRefreshTokenResponse(request);

        assertNotNull(response.accessToken());
        assertNotNull(response.refreshToken());

    }
}
