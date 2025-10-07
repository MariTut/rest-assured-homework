import Data.models.esculajes.Responses.AuthUserResponseBody;
import Data.models.esculajes.Responses.CreateUserResponseBody;
import Steps.esculejas.EsjukalesSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.annotations.Test;


public class EskujalesTests {
    private EsjukalesSteps userSteps = new EsjukalesSteps();
    private  CreateUserResponseBody response;


    @Test
    @Story("Create and Validate User")
    @Description("Create user, login, authenticate and validate user data")
    public void CreateUser()  {

        response = userSteps.createUser(userSteps.createBody());
        userSteps.loginUser(response);
        AuthUserResponseBody responseBody= userSteps.authUser();
        userSteps   .validateAvatarAfterAuth(responseBody)
                .validateEmailAfterAuth(responseBody)
                .validateNameAfterAuth(responseBody)
                .validatePasswordAfterAuth(responseBody)
                .validateRoleAfterAuth(responseBody);


    }




}