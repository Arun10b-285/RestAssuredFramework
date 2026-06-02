package api.tests;

import api.base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetUsersTest extends BaseTest {

    @Test
    public void getUsers(){
        Response response = RestAssured.given().header("x-api-key","reqres_05740f6420564d7a9cb68ceed4db7d6b")
                .when().get("/users?page=2");
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(),200);
    }
}
