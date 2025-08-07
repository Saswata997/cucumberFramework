package resources;

//enum is a special class which contains collection of constants or methods
public enum APIResources {

	AddPlaceAPI("/maps/api/place/add/json"),
	getPlaceAPI("/maps/api/place/get/json"),
	deletePlaceAPI("/maps/api/place/delete/json");
	private String resource;
	
	APIResources(String resource) {

		this.resource=resource;  //this referred to the current class variable, which should be coming from the constructor
	
	}
	
public String getResource() {
	
	return resource;
	
}






}
