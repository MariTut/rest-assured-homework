package Steps;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import lombok.Setter;
import springSecurity.invoker.ApiClient;
import springSecurity.model.*;

import java.util.List;

import static Data.Constants.expectedRoles;
import static org.testng.AssertJUnit.assertTrue;
import static springSecurity.invoker.ResponseSpecBuilders.shouldBeCode;
import static springSecurity.invoker.ResponseSpecBuilders.validatedWith;
import static springSecurity.model.RegisterRequest.RoleEnum.ADMIN;

public class SpringSteps {
    private Faker faker = new Faker();

    @Setter
    private ApiClient apiClientForRegistration;

    @Setter
    private ApiClient apiClientForAuthenticatiom;

    @Setter
    private ApiClient apiClientForResourse;

    @Setter
    private ApiClient apiClientForRefreshToken;

    @Step( "Create a registration request body")
    public RegisterRequest createBodyRequestForRegistration() {
        return new RegisterRequest()
                .email(faker.internet().emailAddress())
                .password( "myPass123!")
                .firstname(faker.name().firstName())
                .lastname(faker.name().lastName())
                .role(ADMIN);
    }

    @Step("Create authentication request body using registration request data")
    public AuthenticationRequest getRequestBodyForAuthentification(RegisterRequest registerRequest){
        return new AuthenticationRequest()
                .email(registerRequest.email())
                .password(registerRequest.password());
    }

    @Step("Call register API with registration request and return authentication response")
    public AuthenticationResponse getAuthenticationResponse(RegisterRequest requestBody){
        return apiClientForRegistration.authentication()
                .register()
                .body(requestBody)
                .executeAs(validatedWith(shouldBeCode(200)));
    }

    @Step( "Call authenticate API with authentication request and return authentication response")
    public AuthenticationResponse getAuthenticationResponse(AuthenticationRequest requestBody){
        return apiClientForAuthenticatiom.authentication()
                .authenticate()
                .body(requestBody)
                .executeAs(validatedWith(shouldBeCode(200)));
    }

    @Step( "Call protected resource endpoint requiring ADMIN role and return the response as string")
    public String getStringResponse( ){
        return  apiClientForResourse.authorization()
                .sayHelloWithRoleAdminAndReadAuthority()
                .execute(validatedWith(shouldBeCode(200))).asString();
    }

    @Step( "Call refresh token API with request body and return new refresh token response")
    public RefreshTokenResponse getRefreshTokenResponse(RefreshTokenRequest request){
        return apiClientForRefreshToken.authentication().refreshToken()
                .body(request)
                .executeAs(validatedWith(shouldBeCode(200)));
    }

    @Step( "")
    public SpringSteps validateResponseContains(List<String> roles){
       assertTrue(roles.containsAll(expectedRoles));
       return this;
    }
}
