package ada.project.test;

import ada.project.vehicleDTO.VehicleRequest;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class VehicleResourceTest {
    @Test
    void shouldCreateAndFetchVehicle() {
        VehicleRequest req = new VehicleRequest();
        req.make = "Volkswagen";
        req.model = "Gol";
        req.year = 2016;
        req.plate = "ABC1D23";
        req.color = "Prata";

        String location = given()
                .contentType(ContentType.JSON)
                .body(req)
                .when().post("/vehicles")
                .then()
                .statusCode(201)
                .header("Location", notNullValue())
                .extract().header("Location");

        given().when().get(location)
                .then()
                .statusCode(200)
                .body("make", equalTo("Volkswagen"))
                .body("model", equalTo("Gol"))
                .body("plate", equalTo("ABC1D23"));
    }
}