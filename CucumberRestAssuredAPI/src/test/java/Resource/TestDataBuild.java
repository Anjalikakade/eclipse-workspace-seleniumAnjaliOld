package Resource;

import java.util.ArrayList;
import java.util.List;

import POJO.AddPlaceGoogle;
import POJO.LocationGoogle;

public class TestDataBuild 
{
	public AddPlaceGoogle addPlacePayload(String name, String address, String lang)
	{
		//Create request by using serialization
		AddPlaceGoogle g= new AddPlaceGoogle();
		g.setAccuracy(50);
		g.setPhone_number("(+91) 983 893 3937");
		g.setName(name);
		g.setAddress(address);
		g.setWebsite("http://google.com");
		g.setLanguage(lang);
		//set Location value
		LocationGoogle l = new LocationGoogle();
		l.setLat(-38.3834976);
		l.setLng(33.427367);
		g.setLocation(l);
		// set types value 
		List<String> list = new ArrayList<String>();
		list.add("shop");
		list.add("shoe park");
		g.setTypes(list);
		return g;
	}
	
	public String deletePlace(String placeID)
	{
		return "{\r\n"
				+ "    \"place_id\":\""+placeID +"\"\r\n"
				+ "}";
	}

}
