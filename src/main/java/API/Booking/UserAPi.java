package API.Booking;


import Models.Booking.Request.UpdateRequestBody;
import io.restassured.response.Response;

import static API.Booking.BaseAPI.REQ_SPEC_FOR_BOOKING;
import static Homework3.Constants.BookingConstants.BOOKING_WITH_ID_ENDPOINT;
import static io.restassured.RestAssured.given;

public class UserAPi {


    public static Response updateBooking(int bookingId, String token, UpdateRequestBody requestBody) {
        return given()
                .spec(REQ_SPEC_FOR_BOOKING)
                .pathParam("id", bookingId)
                .cookie("token", token)
                .body(requestBody)
                .when()
                .put(BOOKING_WITH_ID_ENDPOINT);
    }


}
