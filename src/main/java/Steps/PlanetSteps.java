package Steps;

import API.Planets.UserApi;
import Models.Planets.Response.GetALL.PlanetSummary;
import Models.Planets.Response.GetALL.PlanetsResponsBody;
import Models.Planets.Response.GetPlanet.DetailPlanetResponseBody;
import io.qameta.allure.Step;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static Constants.PlanetsConstants.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class PlanetSteps {

    @Step("Get all planets")
    public PlanetsResponsBody getPlanets() {
        return UserApi.getALL()
                .then()
                .extract().response().as(PlanetsResponsBody.class);
    }

    @Step("Get details of all planets")
    public List<DetailPlanetResponseBody> getAllDetailPlanets(PlanetsResponsBody response) {
        List<DetailPlanetResponseBody> details = new ArrayList<>();

        for (PlanetSummary planet : response.results()) {
            int id = Integer.parseInt(planet.uid());
            System.out.println("now ID: " + id);

            DetailPlanetResponseBody detail = UserApi.getPlanets(id)
                    .then()
                    .extract().response().as(DetailPlanetResponseBody.class);
            details.add(detail);
        }
        return details;
    }

    @Step("Sort planet details by timestamp descending and get top 3")
    public List<DetailPlanetResponseBody> getSortedDetialBytimestamp(List<DetailPlanetResponseBody> details) {
        List<DetailPlanetResponseBody> sortedDetails = details.stream()
                .sorted(Comparator.comparing(DetailPlanetResponseBody::getTimestamp).reversed()).limit(3)
                .collect(Collectors.toList());
        return sortedDetails;
    }

    @Step("Get top 1 planet by highest rotation period")
    public DetailPlanetResponseBody getTop1PlanetByRotation(List<DetailPlanetResponseBody> details) {
        return details.stream()
                .max(Comparator.comparingInt(p -> Integer.parseInt(p.getResult().properties().rotation_period())))
                .orElse(null);
    }

    @Step("Validate planet is not null")
    public PlanetSteps validatePlanetNotNull(DetailPlanetResponseBody planet) {
        assertThat(PLANET_SHOULD_NOT_BE_NULL, planet, notNullValue());
        return this;
    }

    @Step("Validate planet name is not empty")
    public PlanetSteps validatePlanetNameNotEmpty(DetailPlanetResponseBody planet) {
        String name = planet.getResult().properties().name();
        assertThat(PLANET_NAME_NOT_EMPTY, name, not(isEmptyOrNullString()));
        return this;
    }

    @Step("Validate planet rotation period is not empty")
    public PlanetSteps validatePlanetRotationPeriodIsPositive(DetailPlanetResponseBody planet) {
        String rotation = planet.getResult().properties().rotation_period();
        assertThat(ROTATION_PERIOD_NOT_EMPTY, rotation, not(isEmptyOrNullString()));
        return this;
    }

    @Step("Validate planet climate is not null")
    public PlanetSteps validatePlanetClimateNotNull(DetailPlanetResponseBody planet) {
        String climate = planet.getResult().properties().climate();
        assertThat(CLIMATE_NOT_NULL, climate, notNullValue());
        return this;
    }

    @Step("Validate planet gravity is not null")
    public PlanetSteps validatePlanetGravityNotNull(DetailPlanetResponseBody planet) {
        String gravity = planet.getResult().properties().gravity();
        assertThat(GRAVITY_NOT_NULL, gravity, notNullValue());
        return this;
    }

    @Step("Validate size of top sorted planets list is 3")
    public PlanetSteps validateSizeIsThree(List<DetailPlanetResponseBody> sortedDetails) {
        assertThat("Expected 3 planets", sortedDetails.size(), is(3));
        return this;
    }

    @Step("Validate names of top 3 planets are not empty")
    public PlanetSteps validateNamesNotEmpty(List<DetailPlanetResponseBody> sortedDetails) {
        for (DetailPlanetResponseBody planet : sortedDetails) {
            String name = planet.getResult().properties().name();
            assertThat("Planet name should not be empty", name, not(isEmptyOrNullString()));
        }
        return this;
    }

    @Step("Validate climates of top 3 planets are not null")
    public PlanetSteps validateClimatesNotNull(List<DetailPlanetResponseBody> sortedDetails) {
        for (DetailPlanetResponseBody planet : sortedDetails) {
            String climate = planet.getResult().properties().climate();
            assertThat("Climate should not be null", climate, notNullValue());
        }
        return this;
    }

    @Step("Validate gravity values of top 3 planets are present")
    public PlanetSteps validateGravityPresent(List<DetailPlanetResponseBody> sortedDetails) {
        for (DetailPlanetResponseBody planet : sortedDetails) {
            String gravity = planet.getResult().properties().gravity();
            assertThat("Gravity should be present", gravity, notNullValue());
        }
        return this;
    }

    @Step("Validate timestamps of top 3 planets are recent")
    public PlanetSteps validateTimestampsAreRecent(List<DetailPlanetResponseBody> sortedDetails) {
        for (DetailPlanetResponseBody planet : sortedDetails) {
            LocalDateTime created = planet.getResult().properties().created();
            assertThat(created, lessThanOrEqualTo(LocalDateTime.now()));
        }
        return this;
    }
}
