package files;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import io.restassured.path.json.JsonPath;

public class GraphQLScript {

	public static void main(String args[]) {

//Query
		String queryresponse = given().log().all().header("Content-Type", "application/json").body(
				"{\"query\":\"query($characterId:Int!, $episodeId:Int!){\\n  \\n  character(characterId:$characterId){\\n    \\n    id\\n    name\\n    type\\n    status\\n    gender\\n    \\n    \\n  }\\n  \\n  episode(episodeId:$episodeId){\\n    \\n    name\\n    air_date\\n    episode\\n    \\n  }\\n  \\n  \\n}\",\"variables\":{\"characterId\":16567,\"episodeId\":15851}}")
				.when().post("https://rahulshettyacademy.com/gq/graphql").then().extract().response().asString();

		System.out.println(queryresponse);
		JsonPath js = new JsonPath(queryresponse);
		String characterName = js.getString("data.character.name");
		assertEquals(characterName, "Robin Wiiliams");

//Mutation

		String newCharacter = "Robin Wiiliams";
		String mutationresponse = given().log().all().header("Content-Type", "application/json").body(
				"{\"query\":\"mutation($locationName:String!,$characterName:String!,$episodeName:String!){\\n  \\n  createLocation(location: {name:$locationName, type:\\\"Southzone\\\", dimension:\\\"230\\\"})\\n  {\\n\\n    id\\n    \\n  }\\n  \\n  createCharacter(character:{name:$characterName, type:\\\"Employee\\\", status:\\\"dead\\\",gender:\\\"male\\\",species:\\\"Human\\\",locationId:23166,originId:23166,image:\\\"goodman\\\"}){\\n    \\n    id\\n       \\n  }\\n  \\n  \\n  createEpisode(episode:{name:$episodeName, air_date:\\\"22-08-2025\\\",episode:\\\"25\\\"})\\n  {  \\n    id\\n  \\n  }\\n}\",\"variables\":{\"locationName\":\"New Zealland\",\"characterName\":\""+newCharacter+"\",\"episodeName\":\"Lupin\"}}")
				.when().post("https://rahulshettyacademy.com/gq/graphql").then().extract().response().asString();

		System.out.println(mutationresponse);
		
		
		
		
	}
}
