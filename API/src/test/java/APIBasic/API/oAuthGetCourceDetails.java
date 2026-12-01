package APIBasic.API;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import payload.Reusablemethod;

import static io.restassured.RestAssured.given;

public class oAuthGetCourceDetails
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
		
		//call Api for get Cource details
		
		String res1 = given().queryParam("access_token", token)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();
		System.out.println(res1);
		
		
		
	}

}
