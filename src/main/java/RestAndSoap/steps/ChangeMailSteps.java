package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import api_docs.model.ChangeEmailRequest;
import io.restassured.response.Response;
import lombok.Setter;

import static Helper.Util.newMail;
import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;

public class ChangeMailSteps {

    @Setter
    private ApiClient changeMail;


    public ChangeEmailRequest createBodyForChangeMail() {
        return new ChangeEmailRequest()
                .newEmail(newMail);
    }

    public Response getChangeMailResponse(ChangeEmailRequest changeEmailRequest) {
        return changeMail.userManagement().changeEmail()
                .body(changeEmailRequest)
                .execute(validatedWith(shouldBeCode(200)));

    }

}
