package Resource;

public enum APIResources 
{
	AddplaceAPI("maps/api/place/add/json"),
	getplaceAPI("/maps/api/place/get/json"),
	deletePlace("maps/api/place/delete/json");
	
	private  String resource;
	APIResources(String resource)  // constructor will call and initialize 
	{
		this.resource=resource;
	}
	
	//to return resource name from the above method
	public String getResource()
	{
		return resource;
	}
	

}
