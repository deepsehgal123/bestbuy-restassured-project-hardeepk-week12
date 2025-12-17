package com.bestbuy.testsuite;


import com.bestbuy.testbase.TestBase;
import io.restassured.response.Response;
import org.junit.Test;
import java.util.List;
import static io.restassured.RestAssured.given;


public class StoresExtractionTest extends TestBase {


    @Test
    public void extractStoresData() {
        Response response = given().when().get("/stores");

        int limit = response.path("limit");
        int total = response.path("total");
        String fifthName = response.path("data[4].name");
        List<String> allNames = response.path("data.name");
        List<Integer> allStoreIds = response.path("data.id");

        System.out.println("Limit: " + limit);
        System.out.println("Total: " + total);
        System.out.println("5th Store: " + fifthName);
        System.out.println("Total Stores: " + allNames.size());
    }
}
