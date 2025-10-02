package Homework3.Steps.Booker;

import Homework3.Api.RestfulBooking.UserAPi;
import Homework3.models.booking.Requests.Create.BookingDatesForCreate;
import Homework3.models.booking.Requests.Create.BookingRequestBody;
import Homework3.models.booking.Responses.Create.CreateResponseBody;
import Homework3.models.booking.Responses.Get.GetResponseBody;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import io.qameta.allure.Step;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class CreateBookingSteps {

    private final Faker faker = new Faker();

    @Step("Create body for booking request")
    public BookingRequestBody createBodyForBookingRequest() {
        return new BookingRequestBody()
                .firstname(faker.name().firstName())
                .lastname(faker.name().lastName())
                .totalprice(faker.number().numberBetween(50, 500))
                .bookingdates(new BookingDatesForCreate()
                        .checkin("2018-01-01")
                        .checkout("3000-01-01"))
                .depositpaid(faker.bool().bool())
                .additionalneeds(faker.food().dish());
    }


    @Step("Create booking with request body")
    public CreateResponseBody createBooking(BookingRequestBody bookingRequestBody) {

        return UserAPi.createBooking(bookingRequestBody)
                .then().statusCode(200)
                .log().all().extract().as(CreateResponseBody.class);

    }


    @Step("Validate booking is created correctly")
    public CreateBookingSteps ValidateBookIsCreated(BookingRequestBody requestBody, GetResponseBody responseBody) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode expectedNode = mapper.valueToTree(requestBody);
        JsonNode actualNode = mapper.valueToTree(responseBody);
        assertThat(actualNode, equalTo(expectedNode));
        return this;
    }


}