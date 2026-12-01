package APIBasic.API;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import payload.addplace;

public class requestSpecification {

	public static void main(String[] args) 
	{
		//spec builder for commom request and reponce
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com") .addQueryParam("key", "qaclick123").
				setContentType(ContentType.JSON).build();
		
		ResponseSpecification res =new ResponseSpecBuilder().expectContentType(ContentType.JSON).expectStatusCode(200).build();
		
		//seperate input value ie: given 
		RequestSpecification request=given().spec(req).log().all().body(addplace.placepayload());
		
		Response response =request.when().post("maps/api/place/add/json")
		.then().spec(res).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response();
		
		System.out.println(response.asString());

	}

}
