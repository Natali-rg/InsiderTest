package insiderTest.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private long petId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
        petId = System.currentTimeMillis(); // Generate dynamic ID
    }

    @Test(priority = 1)
    public void createPetPositive() {
        String petJson = "{ \"id\": " + petId + ", \"name\": \"DoggieTechLead\", \"status\": \"available\" }";

        given()
                .contentType(ContentType.JSON)
                .body(petJson)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("DoggieTechLead"))
                .body("id", equalTo(petId));
    }

    @Test(priority = 2)
    public void getPetPositive() {
        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(200)
                .body("name", equalTo("DoggieTechLead"));
    }

    @Test(priority = 3)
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

    @Test(priority = 4)
    public void deletePetPositive() {
        given()
                .when()
                .delete("/pet/" + petId)
                .then()
                .statusCode(200);
    }

    @Test(priority = 5)
    public void getPetNegative() {
        given()
                .when()
                .get("/pet/" + petId) // Was deleted in previous step
                .then()
                .statusCode(404)
                .body("message", equalTo("Pet not found"));
    }
    @Test(priority = 6)
    public void createPetNegativeInvalidIdType() {
        // Негативний сценарій: передаємо "id" як рядок, хоча очікується число (long)
        String invalidJson = "{ \"id\": \"invalid_id_string\", \"name\": \"BadPet\", \"status\": \"available\" }";

        given()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/pet")
                .then()
                .statusCode(500)
                .body("message", containsString("something bad happened")); // Стандартне повідомлення помилки Petstore
    }

    @Test(priority = 7)
    public void createPetNegativeMalformedJson() {
        // Негативний сценарій: відправляємо поламаний JSON (без закриваючої дужки)
        String malformedJson = "{ \"id\": " + petId + ", \"name\": \"DoggieBroken\"";

        given()
                .contentType(ContentType.JSON)
                .body(malformedJson)
                .when()
                .post("/pet")
                .then()
                .statusCode(400);
    }

    @Test(priority = 8)
    public void createPetNegativeEmptyBody() {
        // Негативний сценарій: відправляємо порожній body, хоча він обов'язковий
        given()
                .contentType(ContentType.JSON)
                .body("") // Порожній рядок
                .when()
                .post("/pet")
                .then()
                .statusCode(anyOf(is(400), is(405)));
    }
}
