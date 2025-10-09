package RestAndSoap.steps;

import api_docs.invoker.ApiClient;
import lombok.Setter;

import static api_docs.invoker.ResponseSpecBuilders.shouldBeCode;
import static api_docs.invoker.ResponseSpecBuilders.validatedWith;

public class ResourseSteps {

    @Setter
    private ApiClient AuthorizationApi;


    public String getStringResponse() {
        return AuthorizationApi.authorization()
                .sayHelloWithRoleAdminAndReadAuthority().
                execute(validatedWith(shouldBeCode(200))).asString();
    }


}
