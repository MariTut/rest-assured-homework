package Homework1;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class GetBooksSteps1 {

    public List<Map<String, Object>> getBooks() {
        RestAssured.baseURI ="https://bookstore.toolsqa.com/";
        Response response= given()
                .basePath("/BookStore/v1")
                .when()
                .get("/Books")
                .then()
                .assertThat().statusCode(200)
                .statusCode(200)
                .body("books", notNullValue()).extract().response();

        return response.path("books");
    }
}
