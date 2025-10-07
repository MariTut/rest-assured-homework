package steps.soap;

import api.soap.ApiClient;
import com.example.springboot.soap.interfaces.AddEmployeeRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import com.example.springboot.soap.interfaces.ObjectFactory;
import io.qameta.allure.Step;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.ResponseBody;
import util.Marshall;

import static api.soap.BaseApi.XML_PATH_CONFIG;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class GetEmployeeByIdSteps {

    @Step("Send GetEmployeeById request and extract response body")
    public ResponseBody getEmployeeByIdAndGetResponse(String id) {
        return ApiClient.getEmploy(id)
                .then().statusCode(200)
                .extract()
                .response()
                .body();
    }

    @Step("Create GetEmployeeByIdRequest with ID")
    public GetEmployeeByIdRequest createGetEmployeeRequest(Long id) {
        ObjectFactory objectFactory = new ObjectFactory();
        GetEmployeeByIdRequest request = objectFactory.createGetEmployeeByIdRequest();
        request.setEmployeeId(id);
        return request;
    }

    @Step("Marshal GetEmployeeByIdRequest to XML")
    public String marshaling(GetEmployeeByIdRequest requestID) {
        return Marshall.marshallSoapRequest(requestID);
    }

    @Step("Parse XML response with predefined namespaces")
    public XmlPath getxml(ResponseBody responseBody) {
        return new XmlPath(responseBody.asString()).using(XML_PATH_CONFIG);
    }

    @Step("Validate employee name matches the request")
    public GetEmployeeByIdSteps validateName(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String name = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:name");
        assertThat(name, equalTo(addEmployeeRequest.getEmployeeInfo().getName()));
        return this;
    }

    @Step("Validate employee ID matches the request")
    public GetEmployeeByIdSteps validateID(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String id = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:employeeId");
        assertThat(id, equalTo(String.valueOf(addEmployeeRequest.getEmployeeInfo().getEmployeeId())));
        return this;
    }

    @Step("Validate employee address matches the request")
    public GetEmployeeByIdSteps validateAddress(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String address = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:address");
        assertThat(address, equalTo(addEmployeeRequest.getEmployeeInfo().getAddress()));
        return this;
    }

    @Step("Validate employee email matches the request")
    public GetEmployeeByIdSteps validateEmail(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String email = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:email");
        assertThat(email, equalTo(addEmployeeRequest.getEmployeeInfo().getEmail()));
        return this;
    }

    @Step("Validate employee phone matches the request")
    public GetEmployeeByIdSteps validatePhone(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String phone = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:phone");
        assertThat(phone, equalTo(addEmployeeRequest.getEmployeeInfo().getPhone()));
        return this;
    }

    @Step("Validate employee department matches the request")
    public GetEmployeeByIdSteps validateDepartment(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String department = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:department");
        assertThat(department, equalTo(addEmployeeRequest.getEmployeeInfo().getDepartment()));
        return this;
    }

    @Step("Validate employee birth date matches the request")
    public GetEmployeeByIdSteps validateDate(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String birthDate = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:birthDate");
        assertThat(birthDate, equalTo(addEmployeeRequest.getEmployeeInfo().getBirthDate().toString()));
        return this;
    }

    @Step("Validate employee salary matches the request")
    public GetEmployeeByIdSteps validateSalary(AddEmployeeRequest addEmployeeRequest, XmlPath xmlPath) {
        String salary = xmlPath.getString("soap:Envelope.soap:Body.ns:getEmployeeByIdResponse.ns:employeeInfo.ns:salary");
        assertThat(salary, equalTo(String.valueOf(addEmployeeRequest.getEmployeeInfo().getSalary())));
        return this;
    }
}
