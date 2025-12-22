package tests;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import constants.Endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ExtentReportManager;

import java.util.*;

public class ReportingDemoTest extends BaseTest {

    @Test
    public void apiTestWithExtentReports(){
        ExtentReports extent = ExtentReportManager.getReport();
        ExtentTest test = extent.createTest("POST API Reporting Demo");
        test.info("Starting POST API execution");

        Map<String, Object> postPayload = new HashMap<>();
        postPayload.put("name", "manohar");
        postPayload.put("job", "Automation Tester");

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(postPayload)
                .when()
                .post(Endpoints.USERS);
        test.info("API request sent");
        Assert.assertEquals(response.getStatusCode(), 201);
        test.pass("Status code validation is done");
        System.out.println(response.asString());
        test.info("Response printed in console");

        // ----- PATCH-----
        Map<String, Object> patchPayload = new HashMap<>();
        patchPayload.put("job", "Lead Engineer");

        Response patchResponse = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .pathParam("id", 1)
                .when()
                .patch(Endpoints.USERS + "/{id}");

//        Assert.assertEquals(patccResponse.getStatusCode(), 200);

        // -----DELETE -----
        Response deleteResponse = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .pathParam("id", 1)
                .when()
                .delete(Endpoints.USERS + "/{id}");
        Assert.assertTrue(deleteResponse.getStatusCode() == 200 || deleteResponse.getStatusCode() == 204);

        extent.flush();

    }
}
