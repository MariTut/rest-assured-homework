package Steps;

import io.restassured.response.ValidatableResponse;
import requests.BookstoreSpec;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;




public class BooksStoreStep extends BookstoreSpec {



    public ValidatableResponse getResponse() {
        return given().spec(setUpForBookstore())
                .when()
                .get()
                .then();
    }


     public BooksStoreStep validatePagesAreLessThan(ValidatableResponse validatableResponse, int pages) {
            validatableResponse.body("books.pages", everyItem(lessThan(pages)));
            return this;
    }



    public BooksStoreStep validateBookAuthorByIndex(ValidatableResponse validatableResponse, int index, String author) {
            validatableResponse
                    .body("books.author["+index+"]", equalTo(author));
            return this;
    }




    }
