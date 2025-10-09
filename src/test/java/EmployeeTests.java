import SOAP.CONFIG.DataBaseConfig;
import SOAP.db.mapper.EmployeeMapper;
import SOAP.db.model.Employee;
import SOAP.steps.AddNewEmployeeSteps;
import SOAP.steps.UpdateFromDbSteps;
import SOAP.steps.UpdateFromServSteps;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdResponse;
import com.example.springboot.soap.interfaces.UpdateEmployeeRequest;
import lombok.Getter;
import org.testng.annotations.Test;

import javax.xml.datatype.DatatypeConfigurationException;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;


public class EmployeeTests {
    EmployeeMapper employeeMapper = DataBaseConfig.dbMapper();
    AddNewEmployeeSteps stepsGetEmp = new AddNewEmployeeSteps();
    UpdateFromServSteps stepsUpdate = new UpdateFromServSteps();
    UpdateFromDbSteps stepsUpdateDB = new UpdateFromDbSteps();
    Employee newEmployee = new Employee();
    Employee updatedEmployee = new Employee();
    Employee updatedEmployeeBYdb = new Employee();

    @Getter
    private static long idForDB;

    @Test(priority = 1)
    public void addNewEmployee() {
        newEmployee = stepsGetEmp.createEmployee(newEmployee);
        employeeMapper.insertEmployee(newEmployee);
        idForDB = newEmployee.getEmployee_id();

        GetEmployeeByIdRequest getEmployeeByIdRequest = stepsGetEmp.createRequest(idForDB);
        String requestID = stepsGetEmp.marshaling(getEmployeeByIdRequest);

        String response = stepsGetEmp.sendRequestAndGetResponse(requestID);

        GetEmployeeByIdResponse getEmployeeByIdResponse = stepsGetEmp.unmarshaling(response);

        Employee getemployee = employeeMapper.getEmployeeById(idForDB);
        stepsGetEmp.validateAll(getEmployeeByIdResponse, getemployee);


    }

    @Test(priority = 2)
    public void updateFromService() throws DatatypeConfigurationException {
        updatedEmployee = stepsUpdate.createUpdatedEmployee(updatedEmployee, idForDB);
        UpdateEmployeeRequest updateEmployeeRequest = stepsUpdate.createRequestUpdate(updatedEmployee);
        String xmlRequest = stepsUpdate.marshaling(updateEmployeeRequest);
        stepsUpdate.sendUpdateRequestAndGetResponse(xmlRequest);

        GetEmployeeByIdRequest getEmployeeByIdRequest = stepsUpdateDB.createRequest(idForDB);

        String requestID = stepsUpdateDB.marshaling(getEmployeeByIdRequest);
        String responseAfterUpdate = stepsUpdateDB.sendRequestAndGetResponse(requestID);

        GetEmployeeByIdResponse getEmployeeByIdResponse = stepsGetEmp.unmarshaling(responseAfterUpdate);


        Employee dbEmployee = employeeMapper.getEmployeeById(idForDB);
        assertThat(dbEmployee.getName(), equalTo(getEmployeeByIdResponse.getEmployeeInfo().getName()));

    }


    @Test(priority = 3)
    public void updateFromDB() {
        updatedEmployeeBYdb = stepsUpdateDB.createUpdateByDB(idForDB, updatedEmployeeBYdb);
        int numb = employeeMapper.updateEmployeeById(updatedEmployeeBYdb);

        assertThat(numb, equalTo(1));
        GetEmployeeByIdRequest getEmployeeByIdRequest = stepsUpdateDB.createRequest(idForDB);

        String requestID = stepsUpdateDB.marshaling(getEmployeeByIdRequest);
        String response = stepsUpdateDB.sendRequestAndGetResponse(requestID);

        GetEmployeeByIdResponse getEmployeeByIdResponse = stepsGetEmp.unmarshaling(response);

        Employee updatedEmployee = employeeMapper.getEmployeeById(idForDB);
        stepsUpdateDB.validateChanges(getEmployeeByIdResponse, updatedEmployee);


    }


}
