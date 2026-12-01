package APIBasic.API;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import payload.addplace;

public class readJsonPayloadFromExternalFile 
{
	//load body from external JSOn file ie.static json file
	//read file in to bytes(Path path) -String

	@Test
	public void addplace() throws IOException
	{
	RestAssured.baseURI="https://rahulshettyacademy.com";
	 String res =given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
			.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Dhananjay Sarak\\OneDrive\\Desktop\\Anjali S\\Addplace.json"))))
			.when().post("maps/api/place/add/json")
			.then().log().all().assertThat().statusCode(200).extract().response().asString();
	}
	
}
