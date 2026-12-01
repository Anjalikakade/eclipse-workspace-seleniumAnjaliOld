package APIBasic.API;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import payload.addplace;

public class extractResponceValue {

	public static void main(String[] args) 
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		 String res =given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body(addplace.placepayload())
				.when().post("maps/api/place/add/json")
				.then().assertThat().statusCode(200).extract().response().asString();
		 
		 //parse response and read place it
		 JsonPath js = new JsonPath(res);
		 String placeid = js.getString("place_id");
		 System.out.println(placeid);
		 
		 //Update Place the address 
		 given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		 .body("{\r\n"
		 		+ "\"place_id\":\""+ placeid +"\",\r\n"
		 		+ "\"address\":\"USA\",\r\n"
		 		+ "\"key\":\"qaclick123\"\r\n"
		 		+ "}")
		 .when().put("maps/api/place/update/json")
		 .then().log().all().assertThat().statusCode(200).body("msg",equalTo("Address successfully updated"));
	}

}
