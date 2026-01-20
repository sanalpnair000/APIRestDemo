package files;
import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
public class GraphQLAutomation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int characterId=801;
		int episodeId=1428;
		
		String response=given().log().all().header("Content-Type","application/json")
				.body("{\"query\":\"query($characterId : Int!,$episodeId : Int!)\\n{\\n  \\n  character(characterId: $characterId)\\n  {\\n    name\\n    gender\\n  }\\n  location(locationId:16967)\\n  {\\n    dimension\\n    created\\n  }\\n\\n  characters(filters: {name:\\\"Rahul\\\"})\\n  \\n  \\n  {\\n    info\\n    {\\n      count\\n    }\\n    result{\\n      name\\n      id\\n     \\n    } \\n    }\\n  episodes(filters: {name:\\\"Rahul\\\"})\\n  {\\n    result\\n    {\\n      id\\n    }\\n  }\\n  episode(episodeId: $episodeId)\\n  {\\n    name\\n    episode\\n  }\\n    \\n  }\\n  \\n  \\n  \\n  \\n\\n\",\"variables\":{\"characterId\":"+characterId+",\"episodeId\":"+episodeId+"}}")
		.when().post("https://rahulshettyacademy.com/gq/graphql")
		.then().extract().response().asString();

		System.out.println(response);
		JsonPath js=new JsonPath(response);
		String characterName=js.getString("data.character.name");
		Assert.assertEquals(characterName, "Rahul");
	
	
	//mutations
	
	String mutationresponse=given().log().all().header("Content-Type","application/json")
			.body("{\"query\":\"mutation($locationName:String!,$characterName:String!,$episodeName:String!)\\n{\\n  createLocation(location:{name:$locationName,type:\\\"northzone\\\",dimension:\\\"4343\\\"})\\n  {\\n    id\\n  }\\n  createCharacter(character:{name:$characterName,type:\\\"terror\\\",status:\\\"alive\\\",species:\\\"human\\\",gender:\\\"male\\\",image:\\\"png\\\",originId:26571,locationId:26571})\\n  {\\n    id\\n  }\\n  createEpisode(episode:{name:$episodeName,air_date:\\\"26-05-2025\\\",episode:\\\"AD24\\\"})\\n  {\\n    id\\n  }\\n  \\n}\",\"variables\":{\"locationName\":\"new zealand\",\"characterName\":\"brandom mcCullum\",\"episodeName\":\"cricketfever\"}}")
	.when().post("https://rahulshettyacademy.com/gq/graphql")
	.then().extract().response().asString();

	System.out.println(mutationresponse);
JsonPath js1=new JsonPath(mutationresponse);
	
	
	}
}
