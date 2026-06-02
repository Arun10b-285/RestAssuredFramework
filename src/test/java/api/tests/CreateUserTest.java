package api.tests;

import api.base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateUserTest extends BaseTest {
    @Test
    public void createUsersTest() {

        String requestBody = "{\n" +
                " \"name\":\"Arun\",\n" +
                "\"job\":\"tester\"\n" + "}";

        Response response = RestAssured.given().header("Content-Type","application/json")
                .header("x-api-key","reqres_05740f6420564d7a9cb68ceed4db7d6b")
                .body(requestBody)
                .when().post("/users");

        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(),201);
        Assert.assertTrue(response.asString().contains("Arun"));
    }
}