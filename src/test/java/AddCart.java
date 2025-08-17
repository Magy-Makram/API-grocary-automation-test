import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class AddCart {
    String base_url = "https://simple-grocery-store-api.click"; // no leading space
    static String cartId;
    String itemId;
@Description("Add cart")
    @Test (priority = 1)
    public void ADDCart() {
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .when()
                .post("/carts")       // add the leading slash
                .then()
                .statusCode(201)
                .extract().response();

        cartId = response.jsonPath().getString("cartId");
        System.out.println("cart created: " + cartId);
    }
    @Description("Show Cart")
    @Test (priority =4 )
    public void get_cart() {
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .when()
                .get("/carts/" + cartId)         // no colon, just the ID
                .then()
                .statusCode(200)                  // GET returns 200 OK
                .extract().response();

        response.prettyPrint();
    }
    @Description("Add items")
    @Test (priority=2)
    public void add_cart_items() {
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)        // tell server it's JSON
                .body("{\n" +
                        "  \"productId\": 2177,\n" +     // valid example product
                        "  \"quantity\": 2\n" +
                        "}")
                .when()
                .post("/carts/" + cartId + "/items")  // no colon
                .then()
                .statusCode(201)                      // item added => 201 Created
                .extract().response();

        response.prettyPrint();
        itemId = response.jsonPath().getString("itemId");
        System.out.println("itemId: " + itemId);
    }
    @Description("Modify items quantity")
    @Test(dependsOnMethods = {"ADDCart", "add_cart_items"},priority = 2)
    public void modify_items() {
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body("{\"quantity\": 3}")
                .when()
                .patch("/carts/" + cartId + "/items/" + itemId)
                .then()
                .statusCode(204)        // update => 204 No Content
                .extract().response();
        response.prettyPrint();


    }
    @Description("replace product")
    @Test(priority = 3)
    public void replace_product() {
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body("{\n" +
                        "   \"productId\":1710,\n" +
                        "   \"quantity\": 3\n" +
                        "}")
                .when()
                .put("/carts/" + cartId + "/items/" + itemId)
                .then()
                .statusCode(204)        // update => 204 No Content
                .extract().response();
        response.prettyPrint();
}
@Description("Delete item ")
    @Test(priority = 5)
    public void delete_item() {
        Response response = RestAssured
                .given()
                .baseUri(base_url)
                .accept(ContentType.JSON)
                .when()
                .delete("/carts/" + cartId + "/items/" + itemId)
                .then()
                .statusCode(204)        // update => 204 No Content
                .extract().response();
        response.prettyPrint();
    }
}