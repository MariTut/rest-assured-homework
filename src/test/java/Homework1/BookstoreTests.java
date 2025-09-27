package Homework1;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.testng.Assert.assertTrue;

public class BookstoreTests {

    private RequestSpecification requestSpec;
    public GetBooksSteps1 getBooksSteps = new GetBooksSteps1();

    List<String> authors = Arrays.asList(
            "Richard E. Silverman",
            "Addy Osmani",
            "Glenn Block et al.",
            "Axel Rauschmayer",
            "Kyle Simpson",
            "Eric Elliott",
            "Marijn Haverbeke",
            "Nicholas C. Zakas"
    );

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://bookstore.toolsqa.com/";

        requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://bookstore.toolsqa.com/")
                .setContentType(ContentType.JSON)
                .build();
    }

    @Test
    public void getBooks() {

        getBooksSteps.getBooks();
    }

    @Test
    public void getAuthorAndTitleOfFirstAndSecondBooks() {
        List<Map<String, Object>> books = getBooksSteps.getBooks();
        assertTrue(books.size() >= 2, "Expected at least 2 books in the response");

        Map<String, Object> firstBook = books.get(0);
        System.out.println("First Book:");
        System.out.println("Title: " + firstBook.get("author"));
        System.out.println("Author: " + firstBook.get("author"));

        Map<String, Object> secondBook = books.get(1);
        System.out.println("Second Book:");
        System.out.println("Title: " + secondBook.get("author"));
        System.out.println("Author: " + secondBook.get("author"));
    }

    @Test
    public void validateEachBookDetailsWithISBN() {
        List<Map<String, Object>> books = getBooksSteps.getBooks();

        for (int i = 0; books.size() > i; i++) {
            String isbn = (String) books.get(i).get("isbn");

            given()
                    .spec(requestSpec)
                    .basePath("/BookStore/v1")
                    .queryParam("ISBN", isbn)
                    .when()
                    .get("/Book")
                    .then()
                    .assertThat()
                    .statusCode(200)
                    .body("title", notNullValue())
                    .body("isbn", equalTo(isbn))
                    .body("publish_date", notNullValue())
                    .body("pages", notNullValue())
                    .body("author", equalTo(authors.get(i)))
                    .extract().response();
        }
    }

    @Test(dataProvider = "Homework1.ISBNdataProvider", dataProviderClass = ISBNdataProvider.class)
    public void testBooksWithDataProvider(String isbn, String author) {
        System.out.println("Testing book with ISBN: " + isbn + " and Author: " + author);

        given()
                .spec(requestSpec)
                .basePath("/BookStore/v1")
                .queryParam("ISBN", isbn)
                .when()
                .get("/Book")
                .then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(200)
                .body("isbn", equalTo(isbn))
                .body("author", equalTo(author))
                .body("title", notNullValue())
                .body("pages", notNullValue())
                .body("publish_date", notNullValue());
    }

    @Test
    public void testDeleteBookUnauthorized() {
        given()
                .spec(requestSpec)
                .basePath("/BookStore/v1")
                .queryParam("isbn", "9781449325862")
                .when()
                .delete("/book")
                .then()
                .log().all()
                .assertThat()
                .statusCode(401)
                .body("message", equalTo("User not authorized!"));
    }
}