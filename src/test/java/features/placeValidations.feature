Feature: Validating Place API's

@AddPlace @Regression
Scenario Outline: Verify if the Place is successfully added using addPlaceAPI
Given Add Place payload with "<name>" "<language>" "<address>"
When user calls "AddPlaceAPI" with "POST" http request
Then API call is successful with status code 200
And "status" in response body is "OK"
And "scope" in response body is "APP"
And verify place_id created maps to "<name>" using "getPlaceAPI"


Examples:
			|name     | language | address            |
			|Madhouse | English  | World cross center |
	#		|Safehouse | Spanish  | Sea cross center |
	
	
@DeletePlace @Regression
Scenario: Verify if Delete Place functionality is working properly
Given DeletePlace Payload
When user calls "deletePlaceAPI" with "POST" http request
Then API call is successful with status code 200
And "status" in response body is "OK"

 
