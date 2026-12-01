package Resource;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utility 
{
	public static RequestSpecification req;
	
	public RequestSpecification requestSpecification() throws IOException
	{
		if(req==null)
		{
			PrintStream stream= new PrintStream(new FileOutputStream("loging.txt"));
			req =new RequestSpecBuilder().setBaseUri(getPropertyValue("baseUrl")).addQueryParam("key", "qaclick123")
					.addFilter(RequestLoggingFilter.logRequestTo(stream))
					.addFilter(ResponseLoggingFilter.logResponseTo(stream))
			.setContentType(ContentType.JSON).build();
			return req;
		}
		return req;
	}
	
	//read the data BaseURl from Global property
	public static String getPropertyValue(String key) throws IOException
	{
		Properties prod = new Properties();
		FileInputStream file = new FileInputStream("C:\\Users\\softtech\\eclipse-workspace\\CucumberRestAssuredAPI\\src\\test\\java\\Resource\\global.properties");
		prod.load(file);
		 return prod.getProperty(key);
	}
	
	public String getJsonPathValue(Response response,String keyvalue)
	{
		String strRes = response.asString();
		JsonPath js= new JsonPath(strRes);
		return js.get(keyvalue).toString();
	}

}
