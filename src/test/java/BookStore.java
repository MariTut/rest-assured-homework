
import Steps.BooksStoreStep;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

public class BookStore {

    BooksStoreStep getBooksStep = new BooksStoreStep();
    ValidatableResponse validatableResponse;


    @Test(priority = 1)
    public void validateBookingTest() {
        validatableResponse = getBooksStep.getResponse();
        getBooksStep.validatePagesAreLessThan(validatableResponse, 1000);
        getBooksStep.validateBookAuthorByIndex(validatableResponse, 0, "Richard E. Silverman")
                .validateBookAuthorByIndex(validatableResponse, 1, "Addy Osmani");

    }

}
