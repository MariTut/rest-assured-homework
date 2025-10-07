package Homework3.Api.Books;


import io.restassured.response.Response;

import static Homework3.Api.Books.BaseApi.REQ_SPEC_BOOKSTORE;
import static Homework3.Constants.BooksConstants.GET_BOOKS_ENDPOINT;
import static io.restassured.RestAssured.given;

public class UserApi {


    public static Response getBooks() {
        return given()
                .spec(REQ_SPEC_BOOKSTORE)
                .when()
                .get(GET_BOOKS_ENDPOINT);
    }


}
