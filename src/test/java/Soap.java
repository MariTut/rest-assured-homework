import com.example.springboot.soap.interfaces.AddEmployeeRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import org.testng.annotations.Test;
import steps.soap.AddEmployeeSteps;
import steps.soap.GetEmployeeByIdSteps;

import javax.xml.datatype.DatatypeConfigurationException;

public class Soap {
    AddEmployeeSteps soapSteps = new AddEmployeeSteps();
    Long ID;
    AddEmployeeRequest addEmployRequet;
    GetEmployeeByIdSteps getEmployeeByIdSteps = new GetEmployeeByIdSteps();

    @Test(priority = 1)
    public void AddEmoloyeeTest() throws DatatypeConfigurationException {

        addEmployRequet = soapSteps.createAddEmployeeRequest();
        String requestString = soapSteps.marshaling(addEmployRequet);
        ID = addEmployRequet.getEmployeeInfo().getEmployeeId();

        Response response = soapSteps.addEmployAndGetResponse(requestString);

        soapSteps.validateAddResponseMessage(response);

    }

    @Test(priority = 2)
    public void GetEmployeeTest() {
        GetEmployeeByIdRequest requestID = getEmployeeByIdSteps.createGetEmployeeRequest(ID);
        String requestString = getEmployeeByIdSteps.marshaling(requestID);

        ResponseBody response = getEmployeeByIdSteps.getEmployeeByIdAndGetResponse(requestString);
        XmlPath xmlPath = getEmployeeByIdSteps.getxml(response);


        getEmployeeByIdSteps.validateName(addEmployRequet, xmlPath)
                .validateID(addEmployRequet, xmlPath)
                .validateAddress(addEmployRequet, xmlPath)
                .validateEmail(addEmployRequet, xmlPath)
                .validatePhone(addEmployRequet, xmlPath)
                .validateDepartment(addEmployRequet, xmlPath)
                .validateDate(addEmployRequet, xmlPath)
                .validateSalary(addEmployRequet, xmlPath);

    }
}