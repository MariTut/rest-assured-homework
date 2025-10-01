package requests;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static Homework1.Constants.DRIVER_BASE_URL;

public class DriverSpec {

    public  RequestSpecification setupForDriver() {
        return new RequestSpecBuilder()
                .setBaseUri(DRIVER_BASE_URL)
                .build();
    }
}
