import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Orders {
    String base_url = "https://simple-grocery-store-api.click";
    String orderId;
@Description("Create order with user token")
    @Test (priority = 1)
    public void Create_order() {

        // 1) Ensure we have a token
        if (API_auth.token == null || API_auth.token.isEmpty()) {
            API_auth.token = RestAssured
                    .given()
                    .baseUri(base_url)
                    .contentType(ContentType.JSON)
                    .body("{\"clientName\":\"auto\",\"clientEmail\":\"auto"
                            + System.currentTimeMillis() + "@example.com\"}")
                    .when()
                    .post("/api-clients")
                    .then()
                    .statusCode(201)
                    .extract().path("accessToken");
        }

        // Ensure have a cart with at least one item
        if (AddCart.cartId == null || AddCart.cartId.isEmpty()) {
            AddCart.cartId = RestAssured
                    .given().baseUri(base_url).contentType(ContentType.JSON)
                    .when().post("/carts")
                    .then().statusCode(201)
                    .extract().path("cartId");

            // add an item so the order can be created
            RestAssured
                    .given()
                    .baseUri(base_url)
                    .contentType(ContentType.JSON)
                    .body("{\"productId\":2177,\"quantity\":1}")
                    .when()
                    .post("/carts/{id}/items", AddCart.cartId)
                    .then()
                    .statusCode(201);
        }

        // Create the order
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + API_auth.token)
                .body("{\"cartId\":\"" + AddCart.cartId + "\",\"customerName\":\"john-doe\"}")
                .when()
                .post("/orders")
                .then()
                .statusCode(201)
                .extract().response();

        orderId = response.jsonPath().getString("orderId");
        System.out.println("order created: " + orderId);
    }
    @Description("Update user order")
    @Test(dependsOnMethods = "Create_order",priority = 2)
    public void update_order() {
        // PATCH returns 204 (no body)
        RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + API_auth.token)
                .body("{\"customerName\":\"Joe Doe\"}")      // <- valid JSON (no extra { })
                .when()
                .patch("/orders/{orderId}", orderId)         // use path param
                .then()
                .statusCode(204);
}
@Description("review user order")
    @Test(priority = 3)
    public void get_order() {
        // PATCH returns 204 (no body)
        RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + API_auth.token)// <- valid JSON (no extra { })
                .when()
                .get("/orders")         // use path param
                .then()
                .statusCode(200);
    }
    @Description("delete user order")
    @Test(priority = 4)
    public void delete_order() {
        // PATCH returns 204 (no body)
        RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + API_auth.token)// <- valid JSON (no extra { })
                .when()
                .delete("/orders/"+orderId)         // use path param
                .then()
                .statusCode(204);
    }
}