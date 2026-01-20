import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.ReusableMethods;
import files.payloads;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.nio.file.Files;
import java.nio.file.Paths;


public class DynamicJson {
	
	@Test(dataProvider="booksdata")
	public void addBook(String isbn,String aisle) {
		RestAssured.baseURI="http://216.10.245.166";
		//body(new String(Files.readAllBytes(Paths.get("eg:C:\\users\download\\addbook.json")))
		String addBook=given().header("content-type", "application/json").body(payloads.addBook(isbn, aisle))
		.when().post("Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		JsonPath js=ReusableMethods.rawJson(addBook);
		String IDbook=js.get("ID");
		System.out.println(IDbook);
	}
	
	@DataProvider(name="booksdata")
	public Object[][] getData() {
		return new Object[][] {{"eeedf","34534"},{"ereewr","3435"},{"eer","323232"}};
	}

}
