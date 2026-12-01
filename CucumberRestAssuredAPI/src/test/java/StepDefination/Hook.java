package StepDefination;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hook
{
	@Before("@DeletePlace")
	public void checkPlaceID() throws IOException
	{
		if(stepdefination.place_id==null)
		{
			stepdefination s= new stepdefination();
			s.add_paylod_to_the_body("Shankar", "29, side layout, India 09", "English");
			s.user_calls_with_post_method("AddplaceAPI", "POST");
			s.verify_get_mapdteails_api_return_place_id_for_anjali("Shankar","getplaceAPI");
		}
	}

}
