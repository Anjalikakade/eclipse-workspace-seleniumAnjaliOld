package APIBasic.API;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class requestSpecExternalPayload {

	public static void main(String[] args) throws IOException 
	{
		RequestSpecification req =new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).
		addQueryParam("key", "qaclick123").build();
		
		ResponseSpecification response =new ResponseSpecBuilder().expectContentType(ContentType.JSON).expectStatusCode(200).build();
		
		 RequestSpecification res =given().log().all().spec(req)
				.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Dhananjay Sarak\\OneDrive\\Desktop\\Anjali S\\Addplace.json"))));
		 
		 String str =res.when().post("maps/api/place/add/json")
				.then().spec(response).extract().response().asString();
		 System.out.println(str); 

	}

}
