package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

@Before("@DeletePlace")

public void beforeScenario() throws IOException {
	
	//write a code to get your place id
	
	StepDefinition steps = new StepDefinition();
	
	if(StepDefinition.place_id==null) {
	steps.add_place_payload_with("Saswata", "English", "Birati");
	steps.user_calls_with_http_request("AddPlaceAPI", "POST");
	steps.verify_place_id_created_maps_to_using("Saswata", "getPlaceAPI");
	}
	//If place id is null , run this code only
	
	
}

}
