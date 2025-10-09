import RestAndSoap.api.ApiClientFactory;
import RestAndSoap.steps.*;
import SOAP.CONFIG.DataBaseConfig;
import SOAP.db.mapper.EmployeeMapper;
import SOAP.db.model.Employee;
import api_docs.invoker.ApiClient;
import api_docs.model.*;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdResponse;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static Helper.Util.newMail;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class Scenario {


    private final ApiClientFactory factory = new ApiClientFactory();

    private final InvalidSteps invalidSteps = new InvalidSteps();
    private final ValidSteps validSteps = new ValidSteps();
    private final ResourseSteps resourseSteps = new ResourseSteps();
    private final ChangePassSteps changePassSteps = new ChangePassSteps();
    private final LogoutSteps logoutSteps = new LogoutSteps();
    private final RefreshTokenSteps refreshTokenSteps = new RefreshTokenSteps();
    private final AuthSteps authSteps = new AuthSteps();
    private final ChangeMailSteps changeMailSteps = new ChangeMailSteps();
    private final Auth2Steps authSteps2 = new Auth2Steps();
    private final soap soap = new soap();
    EmployeeMapper employeeMapper = DataBaseConfig.dbMapper();
    private RegisterUserRequest registerUserRequestINVALID;
    private RegisterUserRequest registerUserRequestVALID;

    String TOKEN;
    String RefreshTOKEN;

    ApiClient apiClientWithToken;
    ApiClient apiClient;
    ApiClient apiClientWithNewToken;


    String newToken;
    long ID;
    String email;


    @BeforeClass
    public void setUp() {
        apiClient = factory.getApiClient();
        invalidSteps.setAuthenticationV2Api(apiClient);
        validSteps.setAuthenticationV2Api(apiClient);

    }

    @Test(priority = 1)
    public void registrationInvalid() {
        registerUserRequestINVALID = invalidSteps.createBodyRequestForInvalidRegistration();
        ErrorResponse errorResponse = invalidSteps.getRegistrationErrorResponse(registerUserRequestINVALID);
        invalidSteps.validateErrorResponse(errorResponse);
    }


    @Test(priority = 2)
    public void registrationValid() {
        registerUserRequestVALID = validSteps.createBodyRequestForValidRegistration();
        AuthenticationResponse response = validSteps.getRegistrationResponse(registerUserRequestVALID);
        TOKEN = response.getAccessToken();
        RefreshTOKEN = response.getRefreshToken();

    }


    @Test(priority = 3)
    public void testProtectedResourceAccess() {
        apiClientWithToken = factory.getApiClientWithToken(TOKEN);
        resourseSteps.setAuthorizationApi(apiClientWithToken);
        resourseSteps.getStringResponse();
    }


    @Test(priority = 4)
    public void changePassword() {
        changePassSteps.setChangePass(apiClientWithToken);
        ChangePasswordRequest changePasswordBody = changePassSteps.createChangePasswordRequestBody();
        changePassSteps.getChangePasswordResponse(changePasswordBody);

    }

    @Test(priority = 5)
    public void logOut() {
        logoutSteps.setLogout(apiClientWithToken);
        RefreshTokenRequest request = logoutSteps.createBodyForLogOut(RefreshTOKEN);
        logoutSteps.logout(request);

    }


    @Test(priority = 6)
    public void refreshToken() {
        refreshTokenSteps.setRefreshTokenapi(apiClientWithToken);
        RefreshTokenRequest request = refreshTokenSteps.createBodyForRefreshToken(RefreshTOKEN);
        ErrorResponse response = refreshTokenSteps.getRefreshtokenResponse(request);
        assertThat(response.getMessage(), equalTo("Failed for [" + RefreshTOKEN + "]: Refresh token does not exist"));
    }


    @Test(priority = 7)
    public void auth() {

        authSteps.setAuthApi(apiClient);
        LoginRequest loginRequest = authSteps.createLoginRequet();
        AuthenticationResponse authenticationResponse = authSteps.getAuthResponse(loginRequest);
        newToken = authenticationResponse.getAccessToken();
        authenticationResponse.getAccessToken();

    }


    @Test(priority = 8)
    public void changeEmail() {
        apiClientWithNewToken = factory.getApiClientWithToken(newToken);
        changeMailSteps.setChangeMail(apiClientWithNewToken);
        ChangeEmailRequest request = changeMailSteps.createBodyForChangeMail();
        changeMailSteps.getChangeMailResponse(request);

    }


    @Test(priority = 9)
    public void auth2() {

        authSteps2.setAuthApi2(apiClientWithNewToken);
        LoginRequest request = authSteps2.createLoginRequet2();
        AuthenticationResponse authenticationResponse = authSteps2.getAuthResponse2(request);
        email = authenticationResponse.getEmail();
        ID = authenticationResponse.getId();
    }


    @Test(priority = 10)
    public void verifySoapEmployeeId() {
        GetEmployeeByIdRequest request = soap.createRequest(EmployeeTests.getIdForDB());
        String xmlRequest = soap.marshaling(request);
        String xmlResponse = soap.sendRequestAndGetResponse(xmlRequest);
        GetEmployeeByIdResponse employeeResponse = soap.unmarshaling(xmlResponse);
        String soapEmail = employeeResponse.getEmployeeInfo().getEmail();
        assertThat(soapEmail, equalTo(newMail));
    }

    @Test(priority = 11)
    public void verifyEmployeeEmailInDatabase() {
        Employee employee = employeeMapper.getEmployeeById(EmployeeTests.getIdForDB());
        Employee employee2 = employeeMapper.getUserById(newMail);
        assertThat(employee.getEmail(), equalTo(newMail));
        assertThat(employee2.getEmail(), equalTo(newMail));
    }


}
