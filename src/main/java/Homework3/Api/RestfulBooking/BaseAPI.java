package Homework3.Api.RestfulBooking;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class BaseAPI {

    public static final String BaseURL = "https://restful-booker.herokuapp.com";

    public static final RequestSpecification REQ_SPEC_FOR_BOOK = new RequestSpecBuilder()
            .setBaseUri(BaseURL)
            .setContentType("application/json")
            .setAccept("application/json")
            .build().log().all();


}
