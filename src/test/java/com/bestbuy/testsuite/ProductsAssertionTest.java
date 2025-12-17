package com.bestbuy.testsuite;

import com.bestbuy.testbase.TestBase;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class ProductsAssertionTest extends TestBase {


    @Test
    public void verifyProductsAssertions() {
        given()
                .when()
                .get("/products")
                .then()
                .statusCode(200)
                .body("total", equalTo(51957))
                .body("limit", equalTo(10))
                .body("data.name", hasItem("Duracell - AAA Batteries (4-Pack)"))
                .body("data.name", hasItems(
                        "Duracell - AA 1.5V CopperTop Batteries (4-Pack)",
                        "Duracell - AA Batteries (8-Pack)",
                        "Energizer - MAX Batteries AA (4-Pack)"))
                .body("data[3].price", equalTo(4.99f))
                .body("data[5].name", equalTo("Duracell - D Batteries (4-Pack)"))
                .body("data[8].id", equalTo(333179));
    }
}

