package Homework3;

import Homework3.Steps.Booker.*;
import Homework3.models.booking.Requests.AuthUserRequestsBody;
import Homework3.models.booking.Requests.Create.BookingRequestBody;
import Homework3.models.booking.Requests.Update.UpdateRequestBody;
import Homework3.models.booking.Responses.Create.CreateResponseBody;
import Homework3.models.booking.Responses.Get.GetResponseBody;
import Homework3.models.booking.Responses.Update.UpdateResponseBody;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class BookingTests {

    CreateUserSteps authTokenSteps = new CreateUserSteps();
    CreateBookingSteps createBookingSteps = new CreateBookingSteps();
    GetBookingSteps getBookingSteps = new GetBookingSteps();
    UpdateBookingSteps updateBookingSteps = new UpdateBookingSteps();
    DeleteBookingSteps deleteBookingSteps = new DeleteBookingSteps();

    private String token;
    private int bookingId;

    @BeforeClass
    @Description("Authenticate user and get token")
    public void authenticate() {
        AuthUserRequestsBody authUserRequestsBody = authTokenSteps.createBody();
        token = authTokenSteps.authUser(authUserRequestsBody).token();
    }

    @Test(priority = 1)
    @Story("Create Booking")
    @Description("Create a new booking and validate it was created successfully")
    public void createBooking() throws JsonProcessingException {

        BookingRequestBody bookingRequestBody = createBookingSteps.createBodyForBookingRequest();
        CreateResponseBody response = createBookingSteps.createBooking(bookingRequestBody);

        bookingId = response.bookingid();

        GetResponseBody getResponseBody = getBookingSteps.getBooking(bookingId);
        createBookingSteps.ValidateBookIsCreated(bookingRequestBody, getResponseBody);//mapperValidate

    }


    @Test(priority = 2)
    @Story("Update Booking")
    @Description("Update an existing booking and validate the changes")
    public void updateBookingAndValidateUpdatedChanges() {

        UpdateRequestBody updateRequestBody = updateBookingSteps.createBodyForUpdate();
        UpdateResponseBody updateResponseBody = updateBookingSteps.updateBooking(bookingId, token, updateRequestBody);

        GetResponseBody getResponseBody = getBookingSteps.getBooking(bookingId);
        updateBookingSteps.validateDataChangedAfterUpdate(updateResponseBody, getResponseBody);
    }


    @Test(priority = 3)
    @Story("Delete Booking")
    @Description("Delete a booking and validate it was deleted successfully")
    public void deleteBooking() {
        Response response = deleteBookingSteps.deleteBooking(bookingId, token);
        response.then().statusCode(201);

        deleteBookingSteps.validateBookingIsDeleted(response);
        getBookingSteps.validateBookingNotFound(bookingId);

    }


}