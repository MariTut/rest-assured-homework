package SOAP.API;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class Base {

    public static RequestSpecification REQ_SPEC_SOAPP = new RequestSpecBuilder()
            .addFilter(new AllureRestAssured())
            .setBaseUri("http://localhost:8087/ws")
            .setContentType(ContentType.XML)
            .addHeader("Content-Type", "text/xml; charset=utf-8")
            .build();
}
