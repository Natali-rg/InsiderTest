package insiderTest.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Epic("PetStore API")
@Feature("CRUD Operations for Pets")
public class ApiTest {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private long petId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
        petId = System.currentTimeMillis();
    }

    @Test(priority = 1, description = "Create a new pet (Positive)")
    @Story("Create Pet")
    public void createPetPositive() {
        String petJson = "{ \"id\": " + petId + ", \"name\": \"DoggieTechLead\", \"status\": \"available\" }";
        createPetRequest(petJson);
    }

    @Step("Send POST request to create pet")
    public void createPetRequest(String body) {
        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("DoggieTechLead"))
                .body("id", equalTo(petId));
    }

    @Test(priority = 2, description = "Get existing pet (Positive)")
    @Story("Get Pet")
    public void getPetPositive() {
        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(200)
                .body("name", equalTo("DoggieTechLead"));
    }

    @Test(priority = 3, description = "Update existing pet (Positive)")
    @Story("Update Pet")
    public void updatePetPositive() {
        String updatedJson = "{ \"id\": " + petId + ", \"name\": \"DoggieSenior\", \"status\": \"sold\" }";

        given()
                .contentType(ContentType.JSON)
                .body(updatedJson)
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("DoggieSenior"))
                .body("status", equalTo("sold"));
    }

    @Test(priority = 4, description = "Delete pet (Positive)")
    @Story("Delete Pet")
    public void deletePetPositive() {
        given()
                .when()
                .delete("/pet/" + petId)
                .then()
                .statusCode(200);
    }

    @Test(priority = 5, description = "Get deleted pet (Negative)")
    @Story("Get Pet")
    public void getPetNegative() {
        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(404)
                .body("message", equalTo("Pet not found"));
    }

    // ... інші негативні тести можна залишити як є або додати їм @Story

    @Test(priority = 6, description = "Create pet with invalid ID type (Negative)")
    public void createPetNegativeInvalidIdType() {
        String invalidJson = "{ \"id\": \"invalid_id_string\", \"name\": \"BadPet\", \"status\": \"available\" }";
        given()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/pet")
                .then()
                .statusCode(500)
                .body("message", containsString("something bad happened"));
    }

    @Test(priority = 7, description = "Create pet with malformed JSON (Negative)")
    public void createPetNegativeMalformedJson() {
        String malformedJson = "{ \"id\": " + petId + ", \"name\": \"DoggieBroken\"";
        given()
                .contentType(ContentType.JSON)
                .body(malformedJson)
                .when()
                .post("/pet")
                .then()
                .statusCode(400);
    }

    @Test(priority = 8, description = "Create pet with empty body (Negative)")
    public void createPetNegativeEmptyBody() {
        given()
                .contentType(ContentType.JSON)
                .body("")
                .when()
                .post("/pet")
                .then()
                .statusCode(anyOf(is(400), is(405)));
    }
}
