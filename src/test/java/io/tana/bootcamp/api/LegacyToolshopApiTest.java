package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    private static final String BASE_URL = "https://api.practicesoftwaretesting.com";
    static String firstProductId;


    @Test
    void shouldReturnProducts() {
        given()
            .when().get(BASE_URL + "/products")
            .then().statusCode(200);
    }

    @Test
    void shouldExtractFirstProductId() {
      firstProductId = given()
                .when().get(BASE_URL + "/products")
        .then()
        .statusCode(200)
        .body("data[0].id", notNullValue())
        .extract().path("data[0].id");
    }
    
    @Test
    void shouldReturnProductWhenValidIdIsProvided() {

       firstProductId = given()
        .when().get(BASE_URL + "/products")
        .then().statusCode(200)
        .extract().path("data[0].id");

         given()
        .when().get(BASE_URL + "/products/" + firstProductId)
        .then().statusCode(200)
        .body("id", equalTo(firstProductId));
    }


    @Test
    void productCount()  {

        given()
            .when().get(BASE_URL + "/products")
            .then().statusCode(200)
            .body("total", greaterThan(0));
    }

    @Test
    void brandsWork() {
        given()
            .when().get(BASE_URL + "/brands")
            .then().statusCode(200)
            .body(notNullValue());
    }

    @Test
    void categories() {
    given()
        .when().get(BASE_URL + "/categories")
        .then()
        .statusCode(200)
        .body("$", not(empty()))
        .body("[0].id", notNullValue())
        .body("[0].name", not(emptyString()))
        .body("[0].slug", not(emptyString()));
    }

    // @Test
    // void searchWorks() {
    //     given().queryParam("q", "hammer")
    //         .when().get(BASE_URL + "/products/search")
    //         .then().statusCode(200);
    // }
}