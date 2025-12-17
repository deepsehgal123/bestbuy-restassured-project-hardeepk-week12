package com.bestbuy.testbase;

import com.bestbuy.constants.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class TestBase {


    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 3030;
        RestAssured.basePath = Path.STORES;
    }

}