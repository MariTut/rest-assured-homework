package Steps;

import com.github.javafaker.Faker;
import io.restassured.response.ValidatableResponse;
import org.json.JSONObject;
import requests.BookingSpec;

import static io.restassured.RestAssured.given;



public class BookingSteps extends BookingSpec {

    private JSONObject bookingBody;
    private Faker faker = new Faker();
    private int bookingId =2;


    public JSONObject createBodyForUpdate() {
        JSONObject bookingDates = new JSONObject();
        bookingDates.put("checkin", "2018-01-01");
        bookingDates.put("checkout", "2019-01-01");

        bookingBody = new JSONObject();
        bookingBody.put("firstname", faker.funnyName().name());
        bookingBody.put("lastname", faker.name().lastName());
        bookingBody.put("totalprice", 99999);
        bookingBody.put("depositpaid", faker.bool().bool());
        bookingBody.put("bookingdates", bookingDates);
        bookingBody.put("additionalneeds", faker.animal().name());
        return bookingBody;
    }


    public ValidatableResponse updateBooking() {
        return given().spec(setUpForBooking()).body(createBodyForUpdate().toString())
                .when()
                .put("/{id}", bookingId)
                .then();

    }

    public BookingSteps extractAndValidateStatusCode(ValidatableResponse validatableResponse) {
        validatableResponse.extract().response().prettyPrint();
        validatableResponse.statusCode(201);
        return this;
    }

    public BookingSteps logResponseIf201(ValidatableResponse validatableResponse) {
        int statusCode = validatableResponse.extract().statusCode();
        if (statusCode == 201) {
            validatableResponse.log().all();
        }
        return this;
    }

}
