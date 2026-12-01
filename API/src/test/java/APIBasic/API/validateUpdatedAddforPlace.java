package APIBasic.API;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import junit.framework.Assert;
import payload.Reusablemethod;
import payload.addplace;

public class validateUpdatedAddforPlace 
{

	public static void main(String[] args) 
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		 String res =given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body(addplace.placepayload())
				.when().post("maps/api/place/add/json")
				.then().assertThat().statusCode(200).extract().response().asString();
		 
		 //parse response and read place it
		 JsonPath js = Reusablemethod.rowJson(res);
		 String placeid = js.getString("place_id");
		 System.out.println(placeid);
		 
		 //Update Place the address and Check address update successfully 
		 String newAdddress ="Kerala";
		 given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		 .body("{\r\n"
		 		+ "\"place_id\":\""+ placeid +"\",\r\n"
		 		+ "\"address\":\""+ newAdddress+" \",\r\n"
		 		+ "\"key\":\"qaclick123\"\r\n"
		 		+ "}")
		 .when().put("maps/api/place/update/json")
		 .then().log().all().assertThat().statusCode(200).body("msg",equalTo("Address successfully updated")).extract().response().asString();
		
		
		//get Place
		 String res1 = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeid)
		.when().get("maps/api/place/get/json")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js1 = Reusablemethod.rowJson(res1);
		String actualadd = js1.getString("address");
		System.out.println("Actual Address:"+actualadd);
		System.out.println("Exptected Address:"+newAdddress);
		//check new address are updated correct only
		Assert.assertEquals(actualadd.trim(), newAdddress.trim());
		
	

	}

}
