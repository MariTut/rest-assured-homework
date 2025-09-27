package requests;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;


import static Homework1.Constants.BOOKSTORE_BASE_URL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.not;

public class BookstoreSpec {


    public  RequestSpecification setUpForBookstore() {
        return new RequestSpecBuilder()
                .setBaseUri(BOOKSTORE_BASE_URL)
                .setBasePath("/BookStore/v1/Books")
                .build().log().all();

    }


}
