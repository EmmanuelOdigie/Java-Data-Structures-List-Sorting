package JavaArrayList; // project created in eclipse

import java.util.ArrayList; //Imported ArrayList class
import java.util.Collections; //Imported collections class

public class JavaSortArrayListPT2 { // created public class named 'friendNameList'

	public static void main(String[] args) { // reads,runs & executes code
		
	// created an object of the imported ArrayList class named 'friendNameList' set as type '<String>'
		ArrayList<String> friendNameList = new ArrayList<String>();
	
	// used object to call onto the '.add' function to add names of friends name into the object
		friendNameList.add("Emmanuel");
		friendNameList.add("Sola");
		friendNameList.add("Ash");
		friendNameList.add("Shauna");
		friendNameList.add("Billybong");
		friendNameList.add("Caoimhe");
		friendNameList.add("Kat");
		
		Collections.sort(friendNameList); // 'Collections.sort' organise the names in alphabetical order
		// from A to Z
		
	// used for loop to create a string(txt) variable called 'name' 
	// it takes data from object 'friendNameList'
	// use 'System.out.println(name)' to display the list of names in the object 'friendNameList'
	// through String variable 'name'
		for(String name: friendNameList) {
			System.out.println(name);
		}

	}

}

// Result:
//Ash
//Billybong
//Caoimhe
//Emmanuel
//Kat
//Shauna
//Sola
