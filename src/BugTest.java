import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

import files.ReusableMethods;


public class BugTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI="https://sanalpadroitminds00.atlassian.net";
		String jiraresponse=given().header("Content-Type", "application/json").header("Authorization", "Basic c2FuYWwucGFkcm9pdG1pbmRzMDBAZ21haWwuY29tOkFUQVRUM3hGZkdGMDJ3ZjVWbnZRWFJZX25KeVV5VXpWS2UwR2hpVXpDM3hhS2FON09EeEdHY3Y3Q1A5SDNBNllISVZRZDhGTUt4ODg5YnFYRDJNSXk0elpBbzR0NXcwTXg5VjdFVExocW9tZm4yNlU5dG9GUGVIUV95ZTJ1eE51MUcwT0J3TmlhZ2JvaWtMV1c1MEs2Y21vdzU0STZQcmxSYngzaUhTanJlWUdZZUlTWV9qT2Nhbz00MjdEN0VBNQ==")
		.body("{\n"
				+ "  \"fields\": {\n"
				+ "    \"project\": {\n"
				+ "      \"key\": \"SCRUM\"\n"
				+ "    },\n"
				+ "    \"summary\": \"screenshot is not working\",\n"
				+ "    \"description\": {\n"
				+ "      \"type\": \"doc\",\n"
				+ "      \"version\": 1,\n"
				+ "      \"content\": [\n"
				+ "        {\n"
				+ "          \"type\": \"paragraph\",\n"
				+ "          \"content\": [\n"
				+ "            {\n"
				+ "              \"type\": \"text\",\n"
				+ "              \"text\": \"Creating an issue using project keys and issue type names using the REST API.\"\n"
				+ "            }\n"
				+ "          ]\n"
				+ "        }\n"
				+ "      ]\n"
				+ "    },\n"
				+ "    \"issuetype\": {\n"
				+ "      \"name\": \"Bug\"\n"
				+ "    }\n"
				+ "  }\n"
				+ "}\n"
				+ "")
		.when().post("rest/api/3/issue")
		.then().assertThat().statusCode(201).extract().response().asString();
		JsonPath js=ReusableMethods.rawJson(jiraresponse);
		String jiraID=js.get("id");
		System.out.println(jiraID);
		
	given().pathParam("key", jiraID).header("Authorization","Basic c2FuYWwucGFkcm9pdG1pbmRzMDBAZ21haWwuY29tOkFUQVRUM3hGZkdGMDJ3ZjVWbnZRWFJZX25KeVV5VXpWS2UwR2hpVXpDM3hhS2FON09EeEdHY3Y3Q1A5SDNBNllISVZRZDhGTUt4ODg5YnFYRDJNSXk0elpBbzR0NXcwTXg5VjdFVExocW9tZm4yNlU5dG9GUGVIUV95ZTJ1eE51MUcwT0J3TmlhZ2JvaWtMV1c1MEs2Y21vdzU0STZQcmxSYngzaUhTanJlWUdZZUlTWV9qT2Nhbz00MjdEN0VBNQ==")
	.header("X-Atlassian-Token","no-check").multiPart("file",new File("/Users/sanalpnair/Desktop/Screenshot 2025-12-07 at 8.58.27 PM.png"))
.when().post("rest/api/3/issue/{key}/attachments")
.then().log().all().assertThat().statusCode(200);
		
		

	}

}
