package steps.country;

import api.country.ApiClient;
import io.qameta.allure.Step;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static data.Constants.ContinentConstants.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CountrySteps {

    ApiClient api2 = new ApiClient();

    @Step("Send request to get country data")
    public Response getCountryResponse() {
        return api2.getCountry()
                .then()
                .statusCode(200)
                .extract().response();
    }

    @Step("Parse response as XML")
    public XmlPath getXmlPath(Response response) {
        return new XmlPath(response.asString());
    }

    @Step("Set XML root")
    public XmlPath setXmlRoot(XmlPath xml) {
        return xml.setRootPath("ArrayOftContinent.tContinent");
    }


    @Step("Extract continent names as list")
    public List<String> getNamesAsList(XmlPath xmlPath) {
        return xmlPath.getList("sName");
    }

    @Step("Extract continent codes as list")
    public List<String> getCodesAsList(XmlPath xmlPath) {
        return xmlPath.getList("sCode");
    }

    @Step("Validate count of all sName node")
    public CountrySteps validateNameSize(List<String> names) {
        assertThat(names, hasSize(6));
        return this;
    }

    @Step("Validate list of all sName node's value")
    public CountrySteps validateNamesValue(List<String> names) {
        assertThat(names, containsInAnyOrder(EXPECTED_CONTINENT_NAMES.toArray()));
        return this;
    }

    @Step("Validate the last tContinent node's sName value")
    public CountrySteps validateLastName(List<String> names) {
        String last = names.get(names.size() - 1);
        assertThat(last, is("The Americas"));
        return this;
    }

    @Step("Validate all expected continents are included")
    public CountrySteps validateAllExpectedContinents(List<String> names) {
        assertThat(names, everyItem(not(emptyOrNullString())));
        return this;
    }

    @Step("Validate that no sName node contains numeric characters")
    public CountrySteps validateNamesDoNotContainNumbers(List<String> names) {
        Pattern digitPattern = Pattern.compile(SCODE_REGEX);
        for (String name : names) {
            assertThat(digitPattern.matcher(name).matches(), is(false));
        }
        return this;
    }

    @Step("Verify that each sName is unique.")
    public CountrySteps validateNamesAreUnique(List<String> names) {
        Set<String> unique = Set.copyOf(names);
        assertThat(unique, hasSize(names.size()));
        return this;
    }

    @Step("find sCode that starting with O and ensure that is Ocenania")
    public CountrySteps validateCodeStartingWithO(List<String> names, List<String> codes) {
        for (int i = 0; i < codes.size(); i++) {
            if (codes.get(i).startsWith("O")) {
                assertThat(names.get(i), is("Ocenania"));
            }
        }
        return this;
    }

    @Step("findAll sName that stars with A and ends with ca")
    public CountrySteps validateNamesStartingAEndingCa(List<String> names) {
        List<String> result = names.stream()
                .filter(s -> s.startsWith("A") && s.endsWith("ca"))
                .collect(Collectors.toList());

        assertThat(result, containsInAnyOrder(CONTINENTS_START_A_END_CA.toArray()));
        return this;
    }

    @Step("Check that sCode values follow a specific pattern (two uppercase letters)")
    public CountrySteps validateSCodes(List<String> sCodes) {
        Pattern pattern = Pattern.compile("^[A-Z]{2}$");

        for (String code : sCodes) {
            assertThat(pattern.matcher(code).matches(), is(true));
        }
        return this;
    }
}
