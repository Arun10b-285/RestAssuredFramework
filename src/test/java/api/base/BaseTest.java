package api.base;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BaseTest {
    @BeforeClass
    public void setup(){
    RestAssured.baseURI = "https://reqres.in/api";
    }
}
