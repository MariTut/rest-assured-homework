package Homework3.Api.Books;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static Homework3.Constants.BooksConstants.BOOK_STORE_URL;

public class BaseApi {


    public static final RequestSpecification REQ_SPEC_BOOKSTORE = new RequestSpecBuilder()
            .setBaseUri(BOOK_STORE_URL)
            .setContentType(ContentType.JSON)
            .build();
}



