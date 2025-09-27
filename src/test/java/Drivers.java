import Steps.DriversStep;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

public class Drivers {

    DriversStep  driversStep = new DriversStep();
    ValidatableResponse validatableResponse;

    @Test(priority = 1)
    public void validateDrivers() {
       
        validatableResponse = driversStep.getDriverResponse() ;
        driversStep    .validateSeriesEqualsTo(validatableResponse,"f1")
                .validateSeasonEqualsTo(validatableResponse,"2025")
                .validateMRDataDriverEqualsTo(validatableResponse)
                .validateDriverFullNameBefore1990(validatableResponse,"Fernando Alonso")
                .validateDriversWhoBornAfter2000AtLeast(validatableResponse,8)
                .validateFrenchDriversCountEqualsTo(validatableResponse,3)
                .validateDriversListInclude(validatableResponse,"Dutch", "Verstappen")
                .validateDriversListInclude(validatableResponse,"Canadian", "Lance Stroll")
                .validateExistAtLeastOneDriver(validatableResponse,"Brazilian");
    }
}
