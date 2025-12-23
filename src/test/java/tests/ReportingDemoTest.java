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

        extent.flush();

    }
}
