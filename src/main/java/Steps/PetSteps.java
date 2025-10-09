package Steps;

import io.qameta.allure.Step;
import lombok.Setter;
import petStore.v3.invoker.ApiClient;
import petStore.v3.model.Order;

import java.time.OffsetDateTime;

import static org.testng.Assert.assertEquals;
import static petStore.v3.invoker.ResponseSpecBuilders.shouldBeCode;
import static petStore.v3.invoker.ResponseSpecBuilders.validatedWith;

public class PetSteps {

    @Setter
    ApiClient apiClient;

    @Step("Create request body for placing a pet order")
    public Order createPetBodyForRequest(){
        return new Order()
                .id(2L)
                .quantity(1)
                .petId(23L)
                .complete(true)
                .shipDate(OffsetDateTime.parse("2025-10-03T06:13:03.594Z"))
                .status(Order.StatusEnum.APPROVED);
    }

    @Step( "Send pet order request and validate the response matches request data")
    public Order getResponseFromOrder(Order requestBody){
        return apiClient.store()
                .placeOrder()
                .body(requestBody)
                .executeAs(validatedWith(shouldBeCode(200))
                        .andThen(response -> {
                            Order order = response.as(Order.class);
                            assertEquals(order.quantity(), requestBody.quantity());
                            assertEquals(order.status(), requestBody.status());
                            assertEquals(order.complete(), requestBody.complete());
                            assertEquals(order.petId(), requestBody.petId());
                            return response; })
                );
    }
}
