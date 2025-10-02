package Homework3.Steps.Booker;

import Homework3.Api.RestfulBooking.UserAPi;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class DeleteBookingSteps {

    @Step("Delete booking with ID: {bookingId}")
    public Response deleteBooking(int bookingId, String token) {
        return UserAPi.deleteBooking(String.valueOf(bookingId), token)
                .then()
                .statusCode(201)
                .log().all()
                .extract().response();
    }


    @Step("Validate booking is deleted")
    public DeleteBookingSteps validateBookingIsDeleted(Response response) {
        String body = response.asString();
        assertThat(body, equalTo("Created"));
        return this;
    }


}