package payload;

import io.restassured.path.json.JsonPath;

public class Reusablemethod 
{
	public  static JsonPath rowJson(String response)
	{
		JsonPath js = new JsonPath(response);
		return js;
	}

}
