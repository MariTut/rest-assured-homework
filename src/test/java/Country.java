import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import steps.country.CountrySteps;

import java.util.List;


public class Country {

    CountrySteps step = new CountrySteps();

    @Test
    public void countryTest() {
        Response response = step.getCountryResponse();
        XmlPath xml = step.getXmlPath(response);
        step.setXmlRoot(xml);

        List<String> sNames = step.getNamesAsList(xml);
        List<String> sCodes = step.getCodesAsList(xml);

        step.validateNameSize(sNames)
                .validateNamesValue(sNames)
                .validateLastName(sNames)
                .validateAllExpectedContinents(sNames)
                .validateNamesAreUnique(sNames)
                .validateNamesDoNotContainNumbers(sNames)
                .validateCodeStartingWithO(sNames, sCodes)
                .validateNamesStartingAEndingCa(sNames)
                .validateSCodes(sCodes);
    }

}

