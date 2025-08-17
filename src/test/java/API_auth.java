import io.qameta.allure.Description;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import io.restassured.response.Response;


public class API_auth {
    String base_url=" https://simple-grocery-store-api.click";
    public static String token;
    @Description("get token and create user")
    @Test
public void api_client(){
    Response response = RestAssured.
            given()
            .contentType(ContentType.JSON)
            .body("{\n" +
                    "   \"clientName\": \"magy3\",\n" +
                    "   \"clientEmail\": \"magy" + System.currentTimeMillis() + "@example.com\"\n" +
                    "}")
            .when()
            .post(base_url + "/api-clients");

    response.then().statusCode(201);

    // extract token from response
    token = response.jsonPath().getString("accessToken");
    System.out.println("Token created: " + token);
}
}
