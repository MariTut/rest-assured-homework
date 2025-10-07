package API.Booking;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static Constants.BookingConstants.BaseURL;

public class BaseAPI {

    public static final RequestSpecification REQ_SPEC_FOR_BOOKING = new RequestSpecBuilder()
            .setBaseUri(BaseURL)
            .setContentType("application/json")
            .setAccept("application/json")
            .build().log().all();


}
