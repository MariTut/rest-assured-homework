import Steps.BookingSteps;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Booking {

    BookingSteps  bookingSteps = new BookingSteps();
    ValidatableResponse validatableResponse;


    @Test
    public void updateBookingTest() {
        bookingSteps.createBodyForUpdate();
        validatableResponse = bookingSteps.updateBooking() ;
        bookingSteps.extractAndValidateStatusCode(validatableResponse)
                .logResponseIf201(validatableResponse);

    }
}
