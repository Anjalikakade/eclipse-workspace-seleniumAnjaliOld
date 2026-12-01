package APIBasic.API;

import io.restassured.RestAssured;
import pojo.addPlace;
import pojo.location;
import pojo.typs;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

public class serializationAddPlace {

	public static void main(String[] args) 
	{
		// read json input from the serialization  and pass bode(polo class object)
		addPlace a= new addPlace();
		a.setAccuracy(50);
		a.setName("Anjali new");
		a.setPhone_number("(+91) 983 893 3937");
		a.setAddress("29, side layout, cohen 09");
		a.setWebsite("http://google.com");
		a.setLanguage("French-IN");
		
		location l = new location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		a.setLocation(l);
		
		List<String> list = new ArrayList<>();
		list.add("shoe park");
		list.add("shop");
		a.setTypes(list);
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(a)
		.when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200);
	}

}
