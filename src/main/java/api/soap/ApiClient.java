package api.soap;

import io.restassured.config.RestAssuredConfig;
import io.restassured.config.XmlConfig;
import io.restassured.response.Response;

import static data.Constants.ContinentConstants.NS;
import static data.Constants.ContinentConstants.SOAP;
import static io.restassured.RestAssured.given;

public class ApiClient extends BaseApi {

    public static Response addEmploy(String addEmployeeRequest) {

        return given()
                .spec(REQ_SPEC_SOAP)
                .config(RestAssuredConfig.config()
                        .xmlConfig(XmlConfig.xmlConfig()
                                .declareNamespace("soap", SOAP)
                                .declareNamespace("ns", NS)))
                .header("SoapAction", "interfaces.soap.springboot.example.com/exampleSoapHttp/addEmployeeRequest")
                .body(addEmployeeRequest)
                .when()
                .post();
    }

    public static Response getEmploy(String id) {

        return given()
                .spec(REQ_SPEC_SOAP)
                .header("SoapAction", "interfaces.soap.springboot.example.com/exampleSoapHttp/getEmployeeByIdRequest")
                .body(id)
                .when()
                .post();
    }


}
