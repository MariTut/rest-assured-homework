package api.country;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseApi {

    public static RequestSpecification REQ_SPEC_COUNTRY = new RequestSpecBuilder()
            .addFilter(new AllureRestAssured())
            .setBaseUri("http://webservices.oorsprong.org/websamples.countryinfo/CountryInfoService.wso")
            .setContentType(ContentType.JSON)
            .build();


}
