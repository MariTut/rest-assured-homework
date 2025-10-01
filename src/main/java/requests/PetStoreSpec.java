package requests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static Homework1.Constants.PETSTORE_BASE_URL;

public class PetStoreSpec {


    protected RequestSpecification getCatStoreSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(PETSTORE_BASE_URL)
                .setBasePath("/pet")
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }
}
