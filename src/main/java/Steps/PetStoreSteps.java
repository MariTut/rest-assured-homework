package Steps;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.json.JSONArray;
import org.json.JSONObject;
import requests.PetStoreSpec;

import java.util.List;
import java.util.Map;
import java.util.Random;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
public class PetStoreSteps extends PetStoreSpec {

    private static final Faker faker = new Faker();
    private final Random random = new Random();

    private JSONObject category;
    private JSONArray photoUrls;
    private JSONArray tags;
    private JSONObject petBody;

    private int petId;
    private String petStatus;
    private String petName;


    public PetStoreSteps generateCategory() {
        category = new JSONObject();
        category.put("id", 1);
        category.put("name", faker.animal().name());
        return this;
    }

    public PetStoreSteps generatePhotoUrls() {
        photoUrls = new JSONArray();
        photoUrls.put(faker.internet().url());
        return this;
    }

    public PetStoreSteps generateTags() {
        tags = new JSONArray();
        JSONObject tag = new JSONObject();
        tag.put("id", 1);
        tag.put("name", faker.lorem().word());
        tags.put(tag);
        return this;
    }

    public PetStoreSteps buildRequestBody() {
        petId = random.nextInt(1, 30000);
        petStatus = "available";
        petBody = new JSONObject();
        petName = faker.cat().name();

        petBody.put("id", petId);
        petBody.put("category", category);
        petBody.put("name", petName);
        petBody.put("photoUrls", photoUrls);
        petBody.put("tags", tags);
        petBody.put("status", petStatus);
        return this;
    }

    public ValidatableResponse addPet() {
        return given()
                .spec(getCatStoreSpec())
                .body(petBody.toString())
                .when()
                .post()
                .then();

    }

    public PetStoreSteps checkStatusCode(ValidatableResponse validatableResponse) {
        validatableResponse.statusCode(200);
        return this;
    }

    public PetStoreSteps logResponse(ValidatableResponse validatableResponse) {
        validatableResponse.log().all();
        return this;
    }



    public PetStoreSteps validatePetInFindByStatus()   {


        Response response = given()
                .spec(getCatStoreSpec())
                .queryParam("status", petStatus)
                .when()
                .get("/findByStatus")
                .then()
                .statusCode(200)
                .body("id", hasItem(petId))
                .extract().response();

        Map<String, Object> matchedPet = findPetById(response, petId);
        if (matchedPet == null) {
            throw new AssertionError("Pet with id " + petId + " not found");
        }

        assertThat(Integer.parseInt(matchedPet.get("id").toString()), equalTo(petId));
        assertThat(matchedPet.get("name").toString(), equalTo(petName));
        assertThat(matchedPet.get("status").toString(), equalTo(petStatus));

        return this;
    }

    private Map<String, Object> findPetById(Response response, int targetId) {
        List<Map<String, Object>> pets = response.jsonPath().getList("");

        for (Map<String, Object> pet : pets) {
            long id = Long.parseLong(pet.get("id").toString());
            if (id == targetId) {
                return pet;
            }
        }
        return null;
    }



}
