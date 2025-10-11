package SOAP.steps;

import SOAP.API.Client;
import SOAP.db.model.Employee;
import Helper.Marshall;
import Helper.Unmarshall;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdResponse;
import com.example.springboot.soap.interfaces.ObjectFactory;
import com.github.javafaker.Faker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Random;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class AddNewEmployeeSteps {

    Faker faker = new Faker();
    Random random = new Random();


    public Employee createEmployee(Employee newEmployee) {
        return newEmployee
                .setEmployee_id(random.nextLong())
                .setName("katooo")
                .setDepartment(faker.company().industry())
                .setPhone(faker.phoneNumber().phoneNumber())
                .setAddress(faker.address().fullAddress())
                .setEmail("mariTuta1@gmail.com")
                .setSalary(new BigDecimal(faker.commerce().price(1000.0, 5000.0)))
                .setBirth_date(LocalDate.now());
    }


    public String sendRequestAndGetResponse(String id) {
        return Client.getEmployee(id)
                .then().statusCode(200)
                .extract().response().asString();

    }

    public GetEmployeeByIdRequest createRequest(Long id) {
        return new ObjectFactory()
                .createGetEmployeeByIdRequest()
                .withEmployeeId(id);
    }

    public GetEmployeeByIdResponse unmarshaling(String response) {
        return Unmarshall.unmarshallResponse(response, GetEmployeeByIdResponse.class);
    }

    public String marshaling(GetEmployeeByIdRequest requestID) {
        return Marshall.marshallSoapRequest(requestID);
    }

    public void validateAll(GetEmployeeByIdResponse getEmployeeByIdResponse, Employee newEmployee) {

        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getEmployeeId(), equalTo(newEmployee.getEmployee_id()));
        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getName(), equalTo(newEmployee.getName()));
        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getSalary(), equalTo(newEmployee.getSalary()));
        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getEmail(), equalTo(newEmployee.getEmail()));
        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getAddress(), equalTo(newEmployee.getAddress()));


    }


}
