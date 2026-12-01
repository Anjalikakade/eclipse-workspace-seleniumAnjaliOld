package APIBasic.API;

import io.restassured.path.json.JsonPath;
import junit.framework.Assert;
import payload.Reusablemethod;
import payload.addplace;

public class complexJson {

	public static void main(String[] args) 
	{
		//if we have Sample Response/Mock then how to Validate
		
		JsonPath js = Reusablemethod.rowJson(addplace.complexjson());
		
		//print no of cources
		int count = js.getInt("courses.size()");
		System.out.println("No of Cources: "+ count);
		
		//Print Purchase Amount
		int purchaseAmount =js.getInt("dashboard.purchaseAmount");
		System.out.println("p Amount: "+ purchaseAmount);
		
		//Print Title of the first course
		String title =js.getString("courses[0].title");
		System.out.println("First: "+ title);
		
		//Print All course titles and their respective Prices
		for(int i=0;i<count;i++)
		{
			String titles = js.getString("courses["+ i +"].title");
			int price =js.getInt("courses["+ i +"].price");
			System.out.println(titles +"-"+ price);
		}
		
		//5. Print no of copies sold by RPA Course
		for(int i=0;i<count;i++)
		{
			String titles = js.getString("courses["+ i +"].title");
			if(titles.equals("RPA"))
			{
				int copie= js.getInt("courses["+ i+"].copies");
				System.out.println("RPA no od copies :"+ copie);
			}
		}
		
		//Verify if Sum of all Course prices matches with Purchase Amount
		int sum =0;
		for(int i=0;i<count;i++)
		{
			int amount =js.getInt("courses["+ i+"].price");
			int copie= js.getInt("courses["+ i+"].copies");
			
			sum = sum + (amount*copie);
			
		}
		
		Assert.assertEquals(sum, purchaseAmount);

	}

}
