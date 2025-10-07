package Homework3.Api.esculejas;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static Homework3.Constants.EscujalesConstants.BaseURL_FOR_ESKUJALES;

public class BaseApi {

    public static final RequestSpecification REQ_SPEC_ = new RequestSpecBuilder()
            .setBaseUri(BaseURL_FOR_ESKUJALES)
            .setContentType("application/json")
            .build().log().all();


}







