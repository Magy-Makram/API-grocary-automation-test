import io.qameta.allure.Description;
import io.restassured.RestAssured;


import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

//import static org.hamcrest.Matchers.*;



public class APi {
    String base_url=" https://simple-grocery-store-api.click";

    Map<String,String> headres= new HashMap<>();
    @Description ("APi status check")
@Test
public void status() {
    RestAssured.

            when().get(base_url + "/status").
            then().statusCode(200).extract().response().prettyPrint();


}




}