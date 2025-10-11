package SOAP.steps;

import SOAP.API.Client;
import SOAP.db.model.Employee;
import Helper.Marshall;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdResponse;
import com.example.springboot.soap.interfaces.ObjectFactory;
import com.github.javafaker.Faker;

import java.math.BigDecimal;
import java.time.LocalDate;

import static Helper.Util.mail;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class UpdateFromDbSteps {
    Faker faker = new Faker();


    public Employee createUpdateByDB(Long id, Employee employee) {
        return employee
                .setEmployee_id(id)
                .setName("mariami")
                .setAddress("adress1")
                .setDepartment(faker.company().industry())
                .setPhone(faker.phoneNumber().phoneNumber())
                .setAddress(faker.address().fullAddress())
                .setEmail(mail) // faker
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

    public String marshaling(GetEmployeeByIdRequest requestID) {
        return Marshall.marshallSoapRequest(requestID);
    }

    public void validateChanges(GetEmployeeByIdResponse getEmployeeByIdResponse, Employee updatedeEmp) {

        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getName(), equalTo(updatedeEmp.getName()));
        assertThat(getEmployeeByIdResponse.getEmployeeInfo().getAddress(), equalTo(updatedeEmp.getAddress()));
    }


}
