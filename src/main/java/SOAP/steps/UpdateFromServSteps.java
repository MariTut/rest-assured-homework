package SOAP.steps;

import SOAP.API.Client;
import SOAP.db.model.Employee;
import Helper.Marshall;
import Helper.Unmarshall;
import com.example.springboot.soap.interfaces.EmployeeInfo;
import com.example.springboot.soap.interfaces.ObjectFactory;
import com.example.springboot.soap.interfaces.UpdateEmployeeRequest;
import com.example.springboot.soap.interfaces.UpdateEmployeeResponse;
import com.github.javafaker.Faker;

import javax.xml.datatype.DatatypeConfigurationException;
import java.math.BigDecimal;
import java.time.LocalDate;


public class UpdateFromServSteps {
    Faker faker = new Faker();

    public Employee createUpdatedEmployee(Employee forUpdEmployee, Long id) {
        return forUpdEmployee
                .setEmployee_id(id)
                .setName("katooo")
                .setDepartment(faker.company().industry())
                .setPhone(faker.phoneNumber().phoneNumber())
                .setAddress(faker.address().fullAddress())
                .setEmail("mariTuta1@gmail.com")
                .setSalary(new BigDecimal(faker.commerce().price(1000.0, 5000.0)))
                .setBirth_date(LocalDate.now());
    }

    public UpdateEmployeeResponse unmarshaling(String response) {
        return Unmarshall.unmarshallResponse(response, UpdateEmployeeResponse.class);
    }

    public String marshaling(UpdateEmployeeRequest updatedEmplJaxb) {
        return Marshall.marshallSoapRequest(updatedEmplJaxb);
    }


    public String sendUpdateRequestAndGetResponse(String updateRequestXML) {
        return Client.updateEmployee(updateRequestXML)
                .then()
                .statusCode(200)
                .extract()
                .response().asString();
    }


    public UpdateEmployeeRequest createRequestUpdate(Employee updatedEmployee) throws DatatypeConfigurationException {
        EmployeeInfo employeeInfo = new EmployeeInfo()
                .withEmployeeId(updatedEmployee.getEmployee_id())
                .withName(updatedEmployee.getName());

        // .withBirthDate(DatatypeFactory.newInstance()
        //  .newXMLGregorianCalendar(updatedEmployee.getBirth_date().toString()));

        return new ObjectFactory()
                .createUpdateEmployeeRequest()
                .withEmployeeInfo(employeeInfo);
    }


}
