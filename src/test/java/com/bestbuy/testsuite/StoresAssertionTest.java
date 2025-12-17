package com.bestbuy.testsuite;

import com.bestbuy.testbase.TestBase;
import org.junit.Test;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class StoresAssertionTest extends TestBase {

    @Test
    public void verifyStoresAssertions() {
        given()
                .when()
                .get("/stores")
                .then()
                .statusCode(200)
                .body("total", equalTo(1561))
                .body("limit", equalTo(10))
                .body("data.name", hasItem("Inver Grove Heights"))
                .body("data.name", hasItems("Roseville","Burnsville","Maplewood"))
                .body("data[1].services[2].storeservices.storeId", equalTo(6))
                .body("data.find { it.name == 'Roseville' }.services[0].storeservices.createdAt",
                        notNullValue())
                .body("data[3].state", equalTo("MN"))
                .body("data[8].name", equalTo("Rochester"))
                .body("data[5].id", equalTo(11))
                .body("data[6].services[3].storeservices.serviceId", equalTo(4));
    }
}

