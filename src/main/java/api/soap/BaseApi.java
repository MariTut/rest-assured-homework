package api.soap;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.xml.config.XmlPathConfig;
import io.restassured.specification.RequestSpecification;

import static data.Constants.ContinentConstants.NS;
import static data.Constants.ContinentConstants.SOAP;

public class BaseApi {

    public static RequestSpecification REQ_SPEC_SOAP = new RequestSpecBuilder()
            .addFilter(new AllureRestAssured())
            .setBaseUri("http://localhost:8087/ws")
            .setContentType(ContentType.XML)
            .addHeader("Content-Type", "text/xml; charset=utf-8")
            .build();

    public static XmlPathConfig XML_PATH_CONFIG = new XmlPathConfig()
            .declaredNamespace("soap", SOAP)
            .declaredNamespace("ns", NS);
}
