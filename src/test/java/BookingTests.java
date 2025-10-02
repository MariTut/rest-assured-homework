import Utils.TestSetup;
import Dataprovider.BookingDataProvider;
import Homework3.Steps.Booker.CreateBookingSteps;
import Homework3.Steps.Booker.CreateUserSteps;
import Homework3.models.booking.Requests.AuthUserRequestsBody;
import Homework3.models.booking.Requests.Create.BookingRequestBody;
import Homework3.models.booking.Responses.Create.CreateResponseBody;
import Models.Booking.Request.UpdateRequestBody;
import Models.Booking.Response.UpdateResponseBody;
import Steps.BookingSteps;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BookingTests extends TestSetup {

    CreateUserSteps authTokenSteps = new CreateUserSteps();
    CreateBookingSteps createBookingSteps = new CreateBookingSteps();

    BookingSteps bookingSteps = new BookingSteps();
    UpdateResponseBody responseBody = new UpdateResponseBody();
    String token;
    int bookingId;


    @BeforeClass
    public void getTokenAndId() {
        AuthUserRequestsBody authUserRequestsBody = authTokenSteps.createBody();
        token = authTokenSteps.authUser(authUserRequestsBody).token();

        BookingRequestBody bookingRequestBody = createBookingSteps.createBodyForBookingRequest();
        CreateResponseBody response = createBookingSteps.createBooking(bookingRequestBody);
        bookingId = response.bookingid();
    }


    @Test(dataProvider = "bookingData", dataProviderClass = BookingDataProvider.class)
    public void updateBooking(UpdateRequestBody requestBody) {

        responseBody = bookingSteps.updateBooking(bookingId, token, requestBody);
        bookingSteps.validateLastName(requestBody, responseBody);

    }


}
