import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import files.ReusableMethods;
import files.payloads;


public class Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//validate add place API is working expected  
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().queryParam("key", "qaclick123").header("Content-Type", "application/json")
		.body(payloads.addplace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)")
		.extract().response().asString();
		System.out.println(response);
		
		JsonPath js=new JsonPath(response);
		String placeid=js.getString("place_id");
		System.out.println("place_id:" + placeid);
		
		//validate update place api is working as expected
		String newaddress="summer walk africa";
		
		String putresponse=given().queryParam("key", "qaclick123").header("Content-Type", "application/json").body("{\n"
				+ "    \"place_id\": \""+placeid+"\",\n"
				+ "    \"address\": \""+newaddress+"\",\n"
				+ "    \"key\": \"qaclick123\"\n"
				+ "}")
		.when().put("maps/api/place/update/json")
		.then().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated")).extract().response().asString();
		
		System.out.println(putresponse);
		
		//Getplace
		String getplace=given().queryParam("place_id", placeid).queryParam("key", "qaclick123")
		.when().get("maps/api/place/get/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		JsonPath js1=ReusableMethods.rawJson(getplace);
		String actualaddress=js1.getString("address");
		System.out.println(actualaddress);
		Assert.assertEquals(actualaddress, newaddress);
		
		
		

	}

}
