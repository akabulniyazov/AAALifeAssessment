package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.APIUtils;
import utilities.JsonUtils;

import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class BookerAPITests {

    @Test(groups = {"smoke", "API"})
    public void createBookingApiPositiveTest() {
        // 1. Create booking
        String createBookingBody = JsonUtils.getJson("createBooking");
        Response postResponse = APIUtils.postCall(createBookingBody, "/booking");
        // 2. Validate status code and schema
        Assert.assertEquals(postResponse.statusCode(), 200);
        postResponse.then().body(matchesJsonSchemaInClasspath("apischemas/createBookingResponseSchema.json"));
    }

    @DataProvider(name = "creatingBookingData")
    public Object[][] creatingBookingData() {
        return new Object[][]{
                {Map.of("firstname", ""), 400},
                {Map.of("firstname", "!@#$%"), 400},
                {Map.of("firstname", "more than 50 chars more than 50 chars more than 50 chars more than 50 chars more than 50 chars more than 50 chars more than 50 chars more than 50 chars"), 400},
                {Map.of("lastname", ""), 400},
                {Map.of("lastname", "!@#$%^"), 400},
                {Map.of("totalprice", -1), 400}
        };
    }

    @Test(dataProvider = "creatingBookingData", groups = {"smoke", "API"})
    public void createBookingApiNegativeTest(Map<String, Object> data, int statusCode) {
        // 1. Create booking
        String createBookingBody = JsonUtils.getJsonWithUpdatedData("createBooking", data);
        // 2. Validate status code 400
        Response postResponse = APIUtils.postCall(createBookingBody, "/booking");
        Assert.assertEquals(postResponse.statusCode(), statusCode);
    }

    @Test(groups = {"smoke", "API"})
    public void updateBookingApiPositiveTest() {
        // 1. Create booking
        String createBookingBody = JsonUtils.getJson("createBooking");
        Response postResponse = APIUtils.postCall(createBookingBody, "/booking");
        String firstName = postResponse.body().jsonPath().getString("booking.firstname");
        int bookingId = postResponse.body().jsonPath().getInt("bookingid");
        // 2. Validate status code
        Assert.assertEquals(postResponse.statusCode(), 200);
        // 3. Update booking
        String updatedName = firstName + " - updated";
        Map<String, Object> updatedData = Map.of("firstname", updatedName);
        String updateBooking = JsonUtils.getJsonWithUpdatedData("updateBooking", updatedData);
        Response putResponse = APIUtils.putCall(updateBooking, "/booking/" + bookingId);
        // 4. Validate status code and updated name
        Assert.assertEquals(putResponse.statusCode(), 200);
        String actualName = putResponse.body().jsonPath().getString("firstname");
        Assert.assertEquals(actualName, updatedName);
        //5. Validate schema
        putResponse.then().body(matchesJsonSchemaInClasspath("apischemas/updateBookingResponseSchema.json"));
    }

    @DataProvider(name = "updateBookingData")
    public Object[][] updateBookingData() {
        return new Object[][]{
                {"firstname", "", 400},
                {"firstname", "more than 50 chars more than 50 chars more than 50 chars more than 50 chars more than 50 chars more than 50 chars", 400},
                {"totalprice", -1, 400}
        };
    }

    @Test(dataProvider = "updateBookingData", groups = {"smoke", "API"})
    public void updateBookingApiNegativeTest(String key, Object value, int statusCode) {
        // 1. Create booking
        String createBookingBody = JsonUtils.getJson("createBooking");
        Response postResponse = APIUtils.postCall(createBookingBody, "/booking");
        String firstName = postResponse.body().jsonPath().getString("booking." + key);
        int bookingId = postResponse.body().jsonPath().getInt("bookingid");
        // 2. Validate status code
        Assert.assertEquals(postResponse.statusCode(), 200);
        // 3. Update booking
        Map<String, Object> updatedData = Map.of(key, value);
        String updateBooking = JsonUtils.getJsonWithUpdatedData("updateBooking", updatedData);
        Response putResponse = APIUtils.putCall(updateBooking, "/booking/" + bookingId);
        // 4. Validate status code
        Assert.assertEquals(putResponse.statusCode(), statusCode);
    }

    @Test(groups = {"smoke", "API"})
    public void deleteBookingApiPositiveTest() {
        // 1. Create booking
        String createBookingBody = JsonUtils.getJson("createBooking");
        Response postResponse = APIUtils.postCall(createBookingBody, "/booking");
        String firstName = postResponse.body().jsonPath().getString("booking.firstname");
        int bookingId = postResponse.body().jsonPath().getInt("bookingid");
        // 2. Validate status code
        Assert.assertEquals(postResponse.statusCode(), 200);
        // 3. Delete booking
        Response deleteResponse = APIUtils.deleteCall("/booking/" + bookingId);
        // 4. Validate status code
        Assert.assertEquals(deleteResponse.statusCode(), 201);
    }

    @Test(groups = {"smoke", "API"})
    public void deleteBookingApiNegativeTest() {
        // 1. Create booking
        String createBookingBody = JsonUtils.getJson("createBooking");
        Response postResponse = APIUtils.postCall(createBookingBody, "/booking");
        String firstName = postResponse.body().jsonPath().getString("booking.firstname");
        int bookingId = postResponse.body().jsonPath().getInt("bookingid");
        // 2. Validate status code
        Assert.assertEquals(postResponse.statusCode(), 200);
        // 3. Delete booking
        Response deleteResponse = APIUtils.deleteCall("/booking/" + bookingId);
        // 3. Delete booking again
        deleteResponse = APIUtils.deleteCall("/booking/" + bookingId);
        // 4. Validate error status code
        Assert.assertEquals(deleteResponse.statusCode(), 405);
    }
}
