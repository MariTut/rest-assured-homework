package Homework3.Api.Drivers;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseApi {


    private static final String BASE_URL = "https://api.jolpi.ca";

    public static RequestSpecification REQ_SPEC_DRIVER = new RequestSpecBuilder()
            .setBaseUri(BASE_URL)
            .setContentType(ContentType.JSON)
            .build();


}
