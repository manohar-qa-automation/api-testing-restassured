package tests;
import base.BaseTest;
import constants.Endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;

public class APIChainingTest extends BaseTest {

    @Test
    public void fullUserLifecycleTest(){
        // -----POST-------
        Map<String, Object> postPayload = new HashMap<>();
        postPayload.put("name", "Manu");
        postPayload.put("job", "Automation Engineer");

        Response postResponse = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(postPayload)
                .when()
                .post(Endpoints.USERS);
        Assert.assertEquals(postResponse.getStatusCode(), 201);
        int userId = postResponse.jsonPath().getInt("id");
        System.out.println("user Id: "+ userId);

        // ----- GET ---

        Response getResponse = RestAssured
                .given()
                .pathParam("id", userId)
                .when()
                .get(Endpoints.USERS + "/{id}");
        System.out.println("Get API status code: "+getResponse.getStatusCode());
        System.out.println("GET Response: "+ getResponse.asString());

        Assert.assertEquals(getResponse.getStatusCode(), 404);


        // -----PUT-----
        Map<String, Object> putPayload = new HashMap<>();
        putPayload.put("name", "Manohar");
        putPayload.put("job", "Senior Automation Engineer");

        Response putResponse = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .pathParam("id", userId)
                .when()
                .put(Endpoints.USERS + "/{id}");
        System.out.println("PUT API status code: "+putResponse.getStatusCode());
        System.out.println("PUT Response: "+ putResponse.asString());

        Assert.assertEquals(putResponse.getStatusCode(), 200);

        // ----- PATCH-----
        Map<String, Object> patchPayload = new HashMap<>();
        patchPayload.put("job", "Lead Engineer");

        Response patchResponse = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .pathParam("id", userId)
                .when()
                .patch(Endpoints.USERS + "/{id}");

//        Assert.assertEquals(patccResponse.getStatusCode(), 200);

        // -----DELETE -----
        Response deleteResponse = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .pathParam("id", userId)
                .when()
                .delete(Endpoints.USERS + "/{id}");
        Assert.assertTrue(deleteResponse.getStatusCode() == 200 || deleteResponse.getStatusCode() == 204);
    }

}
