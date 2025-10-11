package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.ChangePasswordRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.Setter;

import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;

public class ChangePassSteps {

    @Setter
    private ApiClient changePass;

    @Step("Create a newPassword request body ")
    public ChangePasswordRequest createChangePasswordRequestBody() {
        return new ChangePasswordRequest()
                .oldPassword("myPass123!")
                .newPassword("someNew555!!");
    }

    public Response getChangePasswordResponse(ChangePasswordRequest changePassBody) {
        return changePass.userManagement().changePassword()
                .body(changePassBody)
                .execute(validatedWith(shouldBeCode(200)));

    }


}
