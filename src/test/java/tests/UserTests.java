package tests;
import constants.Endpoints;
import io.restassured.RestAssured;
import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class UserTests extends BaseTest {

    @Test
    public void getUsers(){
        Response response = RestAssured
                .given()
                .when()
                .get(Endpoints.USERS);

        System.out.println("Get Response: "+ response.asString());

    }
}
