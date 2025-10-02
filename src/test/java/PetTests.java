import Utils.TestSetup;
import Models.Pet.Request.CreatePetRequestBody;
import Models.Pet.Response.CreateResponseBody;
import Steps.CreatePetSteps;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.testng.annotations.Test;

public class PetTests extends TestSetup {
    CreatePetSteps createPetSteps = new CreatePetSteps();

    @Test
    public void Pet() throws JsonProcessingException {
        CreatePetRequestBody requestBody = createPetSteps.createBody();
        CreateResponseBody responseBody = createPetSteps.createPetOrder(requestBody);

        createPetSteps.validateCompleteFlag(requestBody, responseBody)
                .validatePetId(requestBody, responseBody)
                .validateId(requestBody, responseBody)
                .validateQuantity(requestBody, responseBody)
                .validateStatusIsNullBecauseIgnore(responseBody)
                .validateShipDate(responseBody);
    }
}
