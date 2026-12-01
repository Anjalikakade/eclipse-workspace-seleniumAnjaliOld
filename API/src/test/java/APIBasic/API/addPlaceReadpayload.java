package APIBasic.API;

import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import payload.addplace;
import static org.hamcrest.Matchers.equalTo;

import static io.restassured.RestAssured.*;

public class addPlaceReadpayload 
{

	public static void main(String[] args) 
	{
		// read payload from payload class and 
		// validate more response  value 1.body value("scope": "APP") 2.Header value

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(addplace.placepayload())
		.when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)");
		
		
		

	}

}
