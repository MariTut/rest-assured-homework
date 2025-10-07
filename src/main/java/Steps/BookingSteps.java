package Steps;

import API.Booking.UserAPi;
import Models.Booking.Request.BookingDatesReq;
import Models.Booking.Request.UpdateRequestBody;
import Models.Booking.Response.UpdateResponseBody;
import com.github.javafaker.Faker;
import io.qameta.allure.Step;

import java.util.concurrent.ThreadLocalRandom;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class BookingSteps {

    private static final Faker faker = new Faker();

    @Step("Update booking with ID {bookingId}")
    public UpdateResponseBody updateBooking(int bookingId, String token, UpdateRequestBody requestBody) {
        return UserAPi.updateBooking(bookingId, token, requestBody)
                .then().statusCode(200)
                .log().all()
                .extract().as(UpdateResponseBody.class);
    }

    @Step("Validate last name in response matches request")
    public BookingSteps validateLastName(UpdateRequestBody requestBody, UpdateResponseBody response) {
        assertThat(response.lastName(), equalTo(requestBody.lastName()));
        return this;
    }

    @Step("Create a fake booking body using Faker")
    public  UpdateRequestBody createBookingBody() {
        UpdateRequestBody booking = new UpdateRequestBody();

        booking.firstnName(faker.name().firstName());
        booking.lastName(faker.name().lastName());
        booking.totalPrice(ThreadLocalRandom.current().nextInt(100, 500));
        booking.depositPaid(faker.bool().bool());
        booking.additionalNeeds(faker.food().dish());
        booking.passportNo(null);
        booking.saleprice(99.99);

        BookingDatesReq dates = new BookingDatesReq();
        dates.checkin("2024-10-01");
        dates.checkout("2024-10-10");

        booking.bookingdates(dates);

        return booking;
    }
}
