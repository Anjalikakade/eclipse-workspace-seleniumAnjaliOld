package APIBasic.API;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import payload.addplace;

public class addBookwithDataproviderAnno 
{
	@Test(dataProvider = "Book")
	public void addBooks(String name,String id)
	{
		RestAssured.baseURI ="http://216.10.245.166";
		given().log().all().header("Content-Type","application/json")
		.body(addplace.addbook(name,id))
		.when().post("Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200).body("Msg", equalTo("successfully added"));
	}
	
	
	@DataProvider(name="Book")
	public Object[][] getData()
	{
		return new Object[][] {{"bnh","435"},{"kokare","981"},{"hemane","984"}};
	}

}
