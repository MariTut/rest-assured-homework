package requests;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static Homework1.Constants.BOOKING_BASE_URL;

public class BookingSpec {



    public  RequestSpecification setUpForBooking() {
        return new RequestSpecBuilder()
                .setBaseUri(BOOKING_BASE_URL)
                .setBasePath("/booking")
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .setAccept(ContentType.JSON)
                .build().log().all();


    }






}
