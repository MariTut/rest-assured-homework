package API.Pet;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static Constants.PetConstants.URL_PET;

public class BaseApi {


    public static final RequestSpecification REQ_SPEC_PET = new RequestSpecBuilder()
            .setBaseUri(URL_PET)
            .setContentType("application/json")
            .build();


}
