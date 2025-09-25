package com.mdwaseemakram.Sample.ex_04_RestAssured_HTTP_Methods.GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class APITesting008_GET_NonBBDStyle {
    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    String pincode;

    @Test
    public void test_GET_NonBBD(){
        pincode = "560048";

        //Part-1 Given
        r= RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("/IN/"+pincode);

        //Part-2 When
        response = r.when().log().all().get();

        //Part-3 Then
        vr = response.then().log().all();
        vr.statusCode(200);
    }
}
