package com.bestbuy.testsuite;


import com.bestbuy.testbase.TestBase;
import io.restassured.response.Response;
import org.junit.Test;

import java.util.List;

import static io.restassured.RestAssured.given;


public class ProductsExtractionTest extends TestBase {


    @Test
    public void extractProductsData() {
        Response response = given().when().get("/products");

        int limit = response.path("limit");
        int total = response.path("total");
        String fifthProduct = response.path("data[4].name");
        List<String> allNames = response.path("data.name");
        List<Integer> productIds = response.path("data.id");

        System.out.println("Limit: " + limit);
        System.out.println("Total: " + total);
        System.out.println("5th Product: " + fifthProduct);
        System.out.println("Total Products: " + allNames.size());
    }
}

