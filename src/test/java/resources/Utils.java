package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {

	public static RequestSpecification req;
	
public RequestSpecification requestSpecification() throws IOException {
	
	if(req==null) {
	
	PrintStream log = new PrintStream(new FileOutputStream("logging.txt")); //declaring file name to print the reponse as text
	//RestAssured.baseURI = "https://rahulshettyacademy.com";
	 req = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl"))
			.addQueryParam("key", "qaclick123")
			.addFilter(RequestLoggingFilter.logRequestTo(log)) //Log all the requests and store it into logging.txt file
			.addFilter(ResponseLoggingFilter.logResponseTo(log))//Log all the responses and store it into logging.txt file
			.setContentType(ContentType.JSON).build();
	
	 return req;
	}
	return req;
}

  public static String getGlobalValue(String key) throws IOException { //Key value may be dynamic so this can be stored as string value
	
	Properties prop = new Properties(); //Properties use to scan any files which has .properties extension
	FileInputStream file = new FileInputStream("/Users/CODECLOUDS-SASWATAC/eclipse-workspace/Cucumber/src/test/java/resources/global.properties");
	prop.load(file);   //FileInputStream is used to read files
	return prop.getProperty(key); //getProperty is used to get the property of the specified key which has been given as argument
     
}

public String getJsonPath(Response response, String key) {
	
	String responseString = response.asString();
    JsonPath js = new JsonPath(responseString);
    return js.get(key).toString();


}
  
  
  
}
