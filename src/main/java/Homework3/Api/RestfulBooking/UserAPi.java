package Homework3.Api.RestfulBooking;


import Homework3.models.booking.Requests.AuthUserRequestsBody;
import Homework3.models.booking.Requests.Create.BookingRequestBody;
import Homework3.models.booking.Requests.Update.UpdateRequestBody;
import io.restassured.response.Response;

import static Homework3.Api.RestfulBooking.BaseAPI.REQ_SPEC_FOR_BOOK;
import static Homework3.Constants.BookingConstants.*;
import static io.restassured.RestAssured.given;

public class UserAPi {


    public static Response createUser(AuthUserRequestsBody requestsBody) {
        return given()
                .spec(REQ_SPEC_FOR_BOOK)
                .body(requestsBody)
                .when()
                .post(AUTH_ENDPOINT);
    }


    public static Response createBooking(BookingRequestBody bookingRequestBody) {
        return given()
                .spec(REQ_SPEC_FOR_BOOK)
                .body(bookingRequestBody)
                .when()
                .post(BOOKING_ENDPOINT);
    }


    public static Response getBooking(String bookingId) {
        return given()
                .spec(REQ_SPEC_FOR_BOOK)
                .pathParam("id", bookingId)
                .when()
                .get(BOOKING_WITH_ID_ENDPOINT);
    }

    public static Response updateBooking(String bookingId, String token, UpdateRequestBody requestBody) {
        return given()
                .spec(REQ_SPEC_FOR_BOOK)
                .pathParam("id", bookingId)
                .cookie("token", token)
                .body(requestBody)
                .when()
                .patch(BOOKING_WITH_ID_ENDPOINT);
    }


    public static Response deleteBooking(String bookingId, String token) {
        return given()
                .spec(REQ_SPEC_FOR_BOOK)
                .pathParam("id", bookingId)
                .cookie("token", token)
                .when()
                .delete(BOOKING_WITH_ID_ENDPOINT);
    }


}
