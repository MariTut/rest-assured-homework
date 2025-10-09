import Steps.PetSteps;
import Util.ApiPet;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import petStore.v3.model.Order;
import static org.testng.Assert.assertNotNull;

public class PetTests {
    ApiPet apiPet = new ApiPet();
    PetSteps petSteps = new PetSteps();

    @BeforeClass
    public void setUP() {
        petSteps.setApiClient(apiPet.getApiClientForPet());
    }

    @Test
    public void testPet() {
        Order requestBody = petSteps.createPetBodyForRequest();
        Order responseBody = petSteps.getResponseFromOrder(requestBody);
        assertNotNull(responseBody.getId());

    }

}