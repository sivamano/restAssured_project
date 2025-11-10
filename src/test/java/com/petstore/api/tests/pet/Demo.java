package com.petstore.api.tests.pet;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class Demo {

    private final String baseUri = "https://petstore.swagger.io/v2/";
    private final String storeIds = "/store/order";
    private final String petPut = "/pet";

    @Test
    public void getTest() {
        // create a request
        // print the response
        // assert the status code
        // assert the response body

        String storeInventoriesEndpoint = "/store/inventory";

        Response resp
                = given()
                        .baseUri(baseUri)
                        .when()
                        .get(storeInventoriesEndpoint);
        
        System.out.println( resp.statusCode() );
        System.out.println( resp.getHeader("access-control-allow-headers") );
        System.out.println( resp.jsonPath().getString("sold"));
        System.out.println( resp.time() );
        System.out.println( resp.asString() );

        // now to assert the response, we can use ValidatableResponse class

        ValidatableResponse respValidatable = resp.then();
        respValidatable
                    .statusCode(200)
                    .header("access-control-allow-headers","Content-Type, api_key, Authorization")
                    .body("sold",notNullValue())
                    .time(lessThan(2000L))
                    .log().ifValidationFails();
        

    //     resp.log().ifValidationFails();
    //     resp.body("sold", notNullValue());

    // 
    }

    @Test
    public void postTest() {

        

        //create a request with body (post request)
        String body = """ 
        {
          "id": 10909,
          "petId": 1982,
          "quantity": 2,
          "shipDate": "2025-10-05T16:15:00.000Z",
          "status": "placed",
          "complete": true
        }""";
        ValidatableResponse resp1 = given()
                .baseUri(baseUri)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(storeIds)
                .then();

        resp1.log().ifValidationFails();
        resp1.statusCode(200);
    }

    @Test
    public void putTest() {
        // put request
        
        String bodyPut = """
                {
            "id": 0,
            "category": {
                "id": 0,
                "name": "string"
            },
            "name": "doggie",
            "photoUrls": [
                "string"
            ],
            "tags": [
                {
                "id": 0,
                "name": "string"
                }
            ],
            "status": "available"
                
                }
                            """;

        Response resp3
                = given()
                        .baseUri(baseUri)
                        .header("Content-Type", "application/json")
                        .body(bodyPut)
                        .when()
                        .put(petPut);

        resp3.prettyPrint();
        resp3.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("name", equalTo("doggie"));
    }

    @Test
    public void deleteTest() {
        // delete request
        int orderId = 9;
        //String orderIdString = String.valueOf(orderId);
        String orderDelete = "/store/order/" + orderId;

        Response resp4
                = given()
                        .baseUri(baseUri)
                        .when()
                        .delete(orderDelete);

        resp4.prettyPrint();
        resp4.then()
                .log().ifValidationFails()
                .statusCode(404)
                .body("code", equalTo(404))
                .body("type", equalTo("unknown"))
                .body("message", equalTo("Order Not Found"));
    }

}
