package APIBasic.API;

import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBodyExtractionOptions;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;
import pojo.CreateOrderEcom;
import pojo.CreateOrderEcomMain;
import pojo.loginEcom;
import pojo.loginResEcom;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class eCommerceEndToEnd {
	@Test
	public void endToendEcomerse() {
		// login
		loginEcom l = new loginEcom();
		l.setUserEmail("anjalirkakade@gmail.com");
		l.setUserPassword("Anjali@123");
		RequestSpecification reqlogin = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
				.setContentType(ContentType.JSON).build();

		RequestSpecification login = given().log().all().spec(reqlogin).body(l);
		loginResEcom lres = login.when().post("api/ecom/auth/login").then().log().all().extract().response()
				.as(loginResEcom.class);
		String token = lres.getToken();
		String userid = lres.getUserId();
		System.out.println("userid: " + userid);
		System.out.println(token);

		// Add product //usermultiPart for attach image

		RequestSpecification product = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
				.addHeader("Authorization", token).build();
		RequestSpecification padd = given().log().all().spec(product).param("productName", "qwerty")
				.param("productAddedBy", userid).param("productCategory", "fashion")
				.param("productSubCategory", "shirt").param("productPrice", 11500)
				.param("productDescription", "Addias Originals").param("productFor", "women").multiPart("productImage",
						new File("C:\\Users\\Dhananjay Sarak\\OneDrive\\Desktop\\Anjali S\\img.jpg"));

		String pres = padd.when().post("api/ecom/product/add-product").then().log().all().extract().response()
				.asString();
		JsonPath js = new JsonPath(pres);
		String productid = js.getString("productId");
		System.out.println("productid:" + productid);

		// create order
		RequestSpecification reqcreate = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
				.setContentType(ContentType.JSON).addHeader("Authorization", token).build();

		CreateOrderEcom orderDetails = new CreateOrderEcom();
		orderDetails.setCountry("British Indian Ocean Territory");
		orderDetails.setProductOrderedId(productid);

		List<CreateOrderEcom> list = new ArrayList<CreateOrderEcom>();
		list.add(orderDetails);

		CreateOrderEcomMain order = new CreateOrderEcomMain();
		order.setOrders(list);
		RequestSpecification reqOrder = given().log().all().spec(reqcreate).body(order);
		String resorder = reqOrder.when().post("api/ecom/order/create-order").then().log().all().extract().response()
				.asString();


		//delete Order
		
		
		RequestSpecification reqDeleteP= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/")
				.addHeader("Authorization", token).build();
		
		 RequestSpecification reqdelete=given().log().all().spec(reqDeleteP).pathParam("produId", productid);
		 
		 String resDelete =	reqdelete.when().delete("api/ecom/product/delete-product/{produId}")
		.then().log().all().extract().response().asString();
		
		JsonPath js2 = new JsonPath(resDelete);
		String msg = js2.getString("message");
		Assert.assertEquals(msg, "Product Deleted Successfully");
		
	}

}
