package Homework3;

import Homework3.Steps.Drivers.DriversSteps;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

public class DriversTests {

    DriversSteps driversSteps = new DriversSteps();

    @Test
    @Story("Get and Validate Driver")
    @Description("Get driver from API and validate driver object")
    public void getDriver() {

        driversSteps.getDrivers()
                .createObjectToCompare()
                .validateTwoObject();
    }


}