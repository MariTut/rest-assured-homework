package Homework3.Steps.Booker;

import Homework3.Api.RestfulBooking.UserAPi;
import Homework3.models.booking.Requests.Update.UpdateRequestBody;
import Homework3.models.booking.Responses.Get.GetResponseBody;
import Homework3.models.booking.Responses.Update.UpdateResponseBody;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class UpdateBookingSteps {


    @Step("Create body for update request")
    public UpdateRequestBody createBodyForUpdate() {
        return new UpdateRequestBody()
                .firstname("ani")
                .lastname("macharashvili");
    }


    @Step("Update booking with ID: {bookingId}")
    public UpdateResponseBody updateBooking(int bookingId, String token, UpdateRequestBody requestBody) {
        Response response = UserAPi.updateBooking(String.valueOf(bookingId), token, requestBody)
                .then().statusCode(200)
                .log().all().extract().response();
        return response.as(UpdateResponseBody.class);
    }


    @Step("Validate data changed after update")
    public void validateDataChangedAfterUpdate(UpdateResponseBody updatedBody, GetResponseBody getResponseBody) {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode expectedNode = mapper.valueToTree(updatedBody);
        JsonNode actualNode = mapper.valueToTree(getResponseBody);
        assertThat(expectedNode, equalTo(actualNode));

    }


}