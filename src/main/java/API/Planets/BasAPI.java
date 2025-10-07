package API.Planets;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static Constants.PlanetsConstants.BaseURL_PLANETS;

public class BasAPI {


    public static final RequestSpecification REQ_SPEC_FOR_PLANET = new RequestSpecBuilder()
            .setBaseUri(BaseURL_PLANETS)
            .setContentType("application/json")
            .setAccept("application/json")
            .build().log().all();


}
