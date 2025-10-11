package RestAndSoap.steps;

import SOAP.API.Client;
import Helper.Marshall;
import Helper.Unmarshall;
import com.example.springboot.soap.interfaces.GetEmployeeByIdRequest;
import com.example.springboot.soap.interfaces.GetEmployeeByIdResponse;
import com.example.springboot.soap.interfaces.ObjectFactory;

public class soap {


    public GetEmployeeByIdRequest createRequest(Long id) {
        return new ObjectFactory()
                .createGetEmployeeByIdRequest()
                .withEmployeeId(id);
    }

    public String marshaling(GetEmployeeByIdRequest requestID) {
        return Marshall.marshallSoapRequest(requestID);
    }


    public String sendRequestAndGetResponse(String id) {
        return Client.getEmployee(id)
                .then().statusCode(200)
                .extract().response().asString();

    }

    public GetEmployeeByIdResponse unmarshaling(String response) {
        return Unmarshall.unmarshallResponse(response, GetEmployeeByIdResponse.class);
    }


}
