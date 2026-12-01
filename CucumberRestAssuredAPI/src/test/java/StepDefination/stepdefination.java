package StepDefination;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

import java.io.IOException;

import POJO.AddPlaceGoogle;
import POJO.LocationGoogle;
import Resource.APIResources;
import Resource.TestDataBuild;
import Resource.Utility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class stepdefination extends Utility
{

	RequestSpecification res;
	 ResponseSpecification resspec;
	 Response response;
	 static String place_id;
	 TestDataBuild data = new TestDataBuild();
	 @Given("Add paylod to the body {string} {string} {string}")
	 public void add_paylod_to_the_body(String name, String add, String lang) throws IOException 
	{
		
		
		res=given().spec(requestSpecification())
		.body(data.addPlacePayload(name,add,lang));  // read payload from the other POJO class
	    
	}
	@When("User calls {string} with {string} method")
	public void user_calls_with_post_method(String resource,String HttpMethodName) 
	{
		// call enum class method ro read the resource insted of hardcoding
		APIResources apiResource=APIResources.valueOf(resource);
		System.out.println("Resource Name:" +apiResource.getResource()); // print which resource name it picked
		
		resspec =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if(HttpMethodName.equalsIgnoreCase("POST"))
		{
		  response =res.when().post(apiResource.getResource());  // read resource from Eum class
		}
		else if(HttpMethodName.equalsIgnoreCase("GET"))
			response =res.when().get(apiResource.getResource());
		//then().spec(resspec).extract().response();  // no more required
	} 
	@Then("API calls got sucess with Status code {int}")
	public void api_calls_got_sucess_with_status_code(Integer int1) 
	{
		assertEquals(response.getStatusCode(), 200);
		 
	}
	@Then("{string} in resone body is {string}")
	public void in_resone_body_is(String kyevalue, String expectedValue) 
	{
		//String strRes = response.asString();
		//JsonPath js= new JsonPath(strRes);
		assertEquals(getJsonPathValue(response,kyevalue),expectedValue);
	}

	@Then("verify PlaceID created map to {string} by {string}" )
	public void verify_get_mapdteails_api_return_place_id_for_anjali(String expectedName,String resourse) throws IOException 
	{
		//get place id 
		 place_id = getJsonPathValue(response,"place_id");
		//run get API method and read Name variable and check name with expected name
		res=given().spec(requestSpecification()).queryParam("place_id", place_id);
		
		//to call get method used alredy defined method
		user_calls_with_post_method(resourse,"GET");
		// check name field value
		String actualName=getJsonPathValue(response,"name");
		assertEquals(actualName,expectedName);
		
	}
	
	//payload for deletePlace
	@Given("Add Delete Paylod")
	public void add_delete_paylod() throws IOException 
	{
		res=given().spec(requestSpecification())
		.body(data.deletePlace(place_id)); 
	}


}
