package utilities;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class APIUtils {

    public static Response getCall(String endpoint) {
        Response getResponse = given().baseUri(ConfigReader.getProperty("bookerAPIBaseURL"))
                .and().header("Accept", "application/json")
                .and().log().all()
                .when().get(endpoint);
        getResponse.then().log().all();
        return getResponse;
    }

    public static Response postCall(Object body, String endpoint) {
        Response postResponse = given().baseUri(ConfigReader.getProperty("bookerAPIBaseURL"))
                .and().header("Accept", "application/json")
                .and().header("Content-Type", "application/json")
                .and().body(body)
                .and().log().all()
                .when().post(endpoint);
        postResponse.then().log().all();
        return postResponse;
    }

    public static Response putCall(Object body, String endpoint) {
        Response putResponse = given().baseUri(ConfigReader.getProperty("bookerAPIBaseURL"))
                .and().header("Accept", "application/json")
                .and().header("Content-Type", "application/json")
                .and().header("Authorization", "Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .and().body(body)
                .and().log().all()
                .when().put(endpoint);
        putResponse.then().log().all();
        return putResponse;
    }

    public static Response deleteCall(String endpoint) {
        Response deleteResponse = given().baseUri(ConfigReader.getProperty("bookerAPIBaseURL"))
                .and().header("Authorization", "Basic YWRtaW46cGFzc3dvcmQxMjM=")
                .and().log().all()
                .when().delete(endpoint);
        deleteResponse.then().log().all();
        return deleteResponse;
    }
}
