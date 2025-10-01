import Steps.PetStoreSteps;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

public class PetStore {

    private PetStoreSteps catSteps = new PetStoreSteps();;
    ValidatableResponse validatableResponse;


    @Test(priority = 1)
    public void addPetTest() {
        catSteps
                .generateCategory()
                .generatePhotoUrls()
                .generateTags()
                .buildRequestBody();
        validatableResponse=catSteps.addPet();
        catSteps  .checkStatusCode(validatableResponse)
                .logResponse(validatableResponse)
                .validatePetInFindByStatus();
    }
}
