package APIBasic.API;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import payload.Reusablemethod;
import pojo.api;
import pojo.getDetails;
import pojo.webApplication;

public class deSerializationGetCources 
{
	@Test
	public void getcource()
	{
		//create token by calling Authorization API with grant type client credentials
		String res = given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		
		JsonPath js = Reusablemethod.rowJson(res);
		String token = js.getString("access_token");
		System.out.println(token);
		
		//call Api for get Cource details ans Read response by Deserialization
		
		getDetails gc = given().queryParam("access_token", token)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(getDetails.class);
		
		//read the cource URl from the responce
		 System.out.println("URL :" + gc.getUrl());
		 
		 //print the price of cource Rest Assured Automation using Java
		 List<api> li=gc.courses.getApi();
		 for(int i=0;i<li.size();i++)
		 {
			 String title = li.get(i).getCourseTitle();
			 if(title.equalsIgnoreCase("Rest Assured Automation using Java"))
			 {
				 System.out.println(li.get(i).getPrice());
			 }
		 }
		 
		 //print all cource title from webAutomation
		 
		 List<webApplication> web =gc.courses.getWebAutomation();
		 for(int i=0;i<web.size();i++)
		 {
			 System.out.println(web.get(i).getCourseTitle());
		 }
		
		
		
		
	}
}
