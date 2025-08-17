import io.qameta.allure.Description;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class products {
    String base_url=" https://simple-grocery-store-api.click";
    @Description("get all products details")
    @Test
    public void GetProducts() {
        Response response = RestAssured.

                when().get(base_url + "/products").
                then().extract().response();
        response.prettyPrint();
        Assert.assertEquals(response.getStatusCode(),200);

    }
    @Description("get info about specific order")
    @Test
    public void GetProductsid() {
        String productId = "1225";   // your product id

        Response response = RestAssured.
                given()
                .when()
                .get(base_url + "/products/" + productId)   // <-- put ID in path
                .then()
                .extract().response();

        response.prettyPrint();

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
