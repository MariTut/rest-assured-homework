package Steps.Booker;

import Api.RestfulBooking.UserAPi;
import Data.models.booking.Responses.Get.GetResponseBody;
import io.qameta.allure.Step;
import io.restassured.response.Response;


public class GetBookingSteps {

    @Step("Get booking with ID: {bookingId}")
    public GetResponseBody getBooking(int bookingId){
        String bookingIdAsString = String.valueOf(bookingId);
        Response response = UserAPi.getBooking(bookingIdAsString)
                .then().statusCode(200)
                .log().all().extract().response();
        return response.as(GetResponseBody.class);
    }


    @Step("Validate booking with ID: {bookingId} is not found")
    public GetBookingSteps validateBookingNotFound(int bookingId) {
        UserAPi.getBooking(String.valueOf(bookingId))
                .then()
                .statusCode(404);
        return this;
    }











}