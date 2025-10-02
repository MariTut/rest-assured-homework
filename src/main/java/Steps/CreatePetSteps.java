package Steps;

import API.Pet.UserApi;
import Models.Pet.Request.CreatePetRequestBody;
import Models.Pet.Response.CreateResponseBody;
import io.qameta.allure.Step;

import java.time.OffsetDateTime;

import static Constants.PetConstants.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CreatePetSteps {

    @Step("Create request body for creating pet")
    public CreatePetRequestBody createBody() {
        return new CreatePetRequestBody()
                .petId(2)
                .id(3)
                .complete(true)
                .quantity(1)
                .shipDate(OffsetDateTime.now())
                .status("STATUS");
    }

    @Step("Send request to create pet order")
    public CreateResponseBody createPetOrder(CreatePetRequestBody createBody) {
        return UserApi.createPet(createBody).then()
                .statusCode(200).log().all()
                .extract().response().as(CreateResponseBody.class);
    }

    @Step("Validate petId matches in request and response")
    public CreatePetSteps validatePetId(CreatePetRequestBody requestBody, CreateResponseBody responseBody) {
        assertThat(PET_ID_SHOULD_MATCH, responseBody.petId(), equalTo(requestBody.petId()));
        return this;
    }

    @Step("Validate id matches in request and response")
    public CreatePetSteps validateId(CreatePetRequestBody requestBody, CreateResponseBody responseBody) {
        assertThat(ID_SHOULD_MATCH, responseBody.id(), equalTo(requestBody.id()));
        return this;
    }

    @Step("Validate quantity matches in request and response")
    public CreatePetSteps validateQuantity(CreatePetRequestBody requestBody, CreateResponseBody responseBody) {
        assertThat(QUANTITY_SHOULD_MATCH, responseBody.quantity(), equalTo(requestBody.quantity()));
        return this;
    }

    @Step("Validate status is null because it was ignored in request")
    public CreatePetSteps validateStatusIsNullBecauseIgnore(CreateResponseBody responseBody) {
        assertThat(STATUS_SHOULD_BE_NULL, responseBody.status(), nullValue());
        return this;
    }

    @Step("Validate complete flag matches in request and response")
    public CreatePetSteps validateCompleteFlag(CreatePetRequestBody requestBody, CreateResponseBody responseBody) {
        assertThat(COMPLETE_FLAG_SHOULD_MATCH, responseBody.complete(), equalTo(requestBody.complete()));
        return this;
    }

    @Step("Validate shipDate is not null in response")
    public CreatePetSteps validateShipDate(CreateResponseBody responseBody) {
        assertThat(SHIP_DATE_SHOULD_NOT_BE_NULL, responseBody.shipDate(), notNullValue());
        return this;
    }
}
