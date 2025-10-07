package steps.soap;

import api.soap.ApiClient;
import com.example.springboot.soap.interfaces.AddEmployeeRequest;
import com.example.springboot.soap.interfaces.EmployeeInfo;
import com.example.springboot.soap.interfaces.ObjectFactory;
import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import util.Marshall;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import java.math.BigDecimal;
import java.util.Random;

import static data.Constants.ContinentConstants.ADDED_SUCCESSFULLY;
import static org.hamcrest.Matchers.equalTo;

public class AddEmployeeSteps {
    Faker faker = new Faker();

    Random random = new Random();

    @Step("Create AddEmployeeRequest object")
    public AddEmployeeRequest createAddEmployeeRequest() throws DatatypeConfigurationException {
        ObjectFactory objectFactory = new ObjectFactory();
        EmployeeInfo employeeInfo = objectFactory.createEmployeeInfo();

        employeeInfo.setEmployeeId(1000 + random.nextInt(1000));
        employeeInfo.setName(faker.name().firstName());
        employeeInfo.setDepartment(faker.company().industry());
        employeeInfo.setPhone(faker.phoneNumber().phoneNumber());
        employeeInfo.setAddress(faker.address().fullAddress());
        employeeInfo.setEmail(faker.internet().emailAddress());
        employeeInfo.setSalary(new BigDecimal(faker.commerce().price(1000.0, 5000.0)));
        employeeInfo.setBirthDate(DatatypeFactory.newInstance().newXMLGregorianCalendar("1992-03-10"));

        AddEmployeeRequest addEmployeeRequest = objectFactory.createAddEmployeeRequest();
        addEmployeeRequest.setEmployeeInfo(employeeInfo);
        return addEmployeeRequest;
    }

    @Step("Send AddEmployee  request and return response")
    public Response addEmployAndGetResponse(String request) {
        return ApiClient.addEmploy(request)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract().response();
    }

    @Step("Validate that employee was added successfully in the  response")
    public void validateAddResponseMessage(Response response) {
        response.then().body("soap:Envelope.soap:Body.ns:addEmployeeResponse.ns:serviceStatus.ns:message", equalTo(ADDED_SUCCESSFULLY));
    }

    @Step("Marshal AddEmployeeRequest object to  XML string")
    public String marshaling(AddEmployeeRequest addEmployRequet) {
        return Marshall.marshallSoapRequest(addEmployRequet);
    }
}
