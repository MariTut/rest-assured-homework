import Utils.TestSetup;
import Models.Planets.Response.GetALL.PlanetsResponsBody;
import Models.Planets.Response.GetPlanet.DetailPlanetResponseBody;
import Steps.PlanetSteps;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class Planets extends TestSetup {

    PlanetSteps planetSteps = new PlanetSteps();
    PlanetsResponsBody planetsResponsBody = new PlanetsResponsBody();

    List<DetailPlanetResponseBody> details;


    @BeforeClass
    public void getAllPlanets() {
        planetsResponsBody = planetSteps.getPlanets();
        details = planetSteps.getAllDetailPlanets(planetsResponsBody);

    }


    @Test(priority = 1)
    public void getPlanetsByTimestampAndValidate() {
        List<DetailPlanetResponseBody> planets3 = planetSteps.getSortedDetialBytimestamp(details);
        planetSteps.validateSizeIsThree(planets3)
                .validateGravityPresent(planets3)
                .validateClimatesNotNull(planets3)
                .validateNamesNotEmpty(planets3)
                .validateTimestampsAreRecent(planets3);
    }


    @Test(priority = 2)
    public void getPlanetsByRotationPeriodAndValidate() {
        DetailPlanetResponseBody planetByRotation = planetSteps.getTop1PlanetByRotation(details);
        planetSteps.validatePlanetNotNull(planetByRotation)
                .validatePlanetNameNotEmpty(planetByRotation)
                .validatePlanetRotationPeriodIsPositive(planetByRotation)
                .validatePlanetClimateNotNull(planetByRotation)
                .validatePlanetGravityNotNull(planetByRotation);

    }


}
