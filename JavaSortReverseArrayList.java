package JavaArrayList; // project created in eclipse

import java.util.ArrayList; // import ArrayList class
import java.util.Collections; // import Collections class

public class JavaSortReverseArrayList { // created public class 'JavaSortReverseArrayList'

	public static void main(String[] args) { // read, runs & executes code
	
// created object of the imported ArrayList class called 'friendNameList' set ArrayList to String
// by setting it up like this 'ArrayList<String>
		ArrayList<String> friendNameList = new ArrayList<String>();
	
	// used object to call onto the '.add' function to add the names of people into the object
		friendNameList.add("Cristopher");
		friendNameList.add("Sinead");
		friendNameList.add("Mark");
		friendNameList.add("Holly");
		friendNameList.add("Devonte");
		friendNameList.add("Ania");
	
	// used 'collection.sort' method to get the names put into the collection class
	// the '.sort' organised the names in reverse order using 'Collections.reverseOrder()'
	// Done by putting in the object and a comma ',' and the Collections class calling onto the 
	// '.reverseOrder()' function to reverse the order of the names
		Collections.sort(friendNameList, Collections.reverseOrder());
	
	// used for loop to create a String(txt) variable called 'name'
	// the data from object 'friendNameList' is then put into String variable 'name'
	// 'System.out.println(name)' displays the names in reverse order
		for(String name: friendNameList) {
			System.out.println(name);
		}

	}

}

// Result:
//Sinead
//Mark
//Holly
//Devonte
//Cristopher
//Ania

