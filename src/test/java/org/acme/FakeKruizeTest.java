package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class FakeKruizeTest {

    @Test
    public void testP90Endpoint() {
        String requestBody = """
        {
            "values": [10,20,30,40,50,60,70,80,90,100]
        }
        """;

        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("/optimize/cpu")
        .then()
            .statusCode(200)
            .body("p90", equalTo(90.0f));
    }
}
