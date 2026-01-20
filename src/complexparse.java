import files.payloads;
import io.restassured.path.json.JsonPath;

public class complexparse {
	public static void main(String[] args) {

	JsonPath js=new JsonPath(payloads.mockresponse());
	int size=js.getInt("courses.size()");
	System.out.println("1.Print No of courses returned by API:" + size);
	
	int purchaseamount=js.getInt("dashboard.purchaseAmount");
	System.out.println("2.Print Purchase Amount:" +purchaseamount);
	
	String firsttitle=js.get("courses[0].title");
	System.out.println("3.Print Title of the first course:" +firsttitle);
	
	//4. Print All course titles and their respective Prices
	System.out.println("4.Print All course titles and their respective Prices:");

	for(int i=0;i<size;i++) {
		String alltitle=js.get("courses["+i+"].title");
		System.out.println(alltitle);
	}
	
	//5. Print no of copies sold by RPA Course
	System.out.println("5.Print no of copies sold by RPA Course");
	for(int i=0;i<size;i++) {
		
		String alltitle=js.get("courses["+i+"].title");
		if(alltitle.equalsIgnoreCase("RPA")) {
			int copies=js.getInt("courses["+i+"].copies");
			System.out.println(copies);
			break;
		}
	}




	
		
		
		
	}	

}
