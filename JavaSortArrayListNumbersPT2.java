package JavaArrayList; // project created in eclipse

import java.util.ArrayList; //Imported ArrayList class
import java.util.Collections; //Imported collections class

public class JavaSortArrayListNumbersPT2 { // created public class named 'friendNameList'

	public static void main(String[] args) { // reads,runs & executes code
// created an object of the imported ArrayList class named 'myOrganisedNumbers' as set to Integer 
// ArrayList<Integer>
		ArrayList<Integer> myOrganisedNumbers = new ArrayList<Integer>();
		
// used object created to call onto the '.add' function to add numbers into the object
		myOrganisedNumbers.add(5);
		myOrganisedNumbers.add(43);
		myOrganisedNumbers.add(21);
		myOrganisedNumbers.add(98);
		myOrganisedNumbers.add(105);
		myOrganisedNumbers.add(12);
		myOrganisedNumbers.add(26);
		
		Collections.sort(myOrganisedNumbers); // 'Collections.sort' it sorts out number numerically
		// From the smallest to the biggest number
		
		// for loop set up to set the variable 'numbers' as an integer and take in all the numbers
		// from object 'myOrganisedNumbers' 
		// 'System.out.println(numbers)' displays the numbers numerically from the smallest to the largest
		for(int numbers: myOrganisedNumbers) {
			System.out.println(numbers);
		}
		
	}

}
 // Result:
// 5
//12
//21
//26
//43
//98
//105

