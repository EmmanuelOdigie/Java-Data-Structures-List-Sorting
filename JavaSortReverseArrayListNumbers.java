package JavaArrayList; // project created in eclipse

import java.util.ArrayList;// imported ArrayList class
import java.util.Collections;//imported Collection class

public class JavaSortReverseArrayListNumbers { // created public class named 'JavaSortReverseArrayListNumbers'

	public static void main(String[] args) { //reads, run & executes code
	
	// created object of the class called 'reverseNumbers' the ArrayList class was set up as an Integer
	// = ArrayList<Integer>
		ArrayList<Integer> reverseNumbers = new ArrayList<Integer> ();
	
	// used object to call onto the '.add' function to add the numbers onto the object
		reverseNumbers.add(22);
		reverseNumbers.add(94);
		reverseNumbers.add(66);
		reverseNumbers.add(38);
		reverseNumbers.add(26);
		reverseNumbers.add(73);
		reverseNumbers.add(81);
	
	// Used the collection class and the function '.sort' to arrange the numbers
	// in the brackets, the object that has all the number stored in 'reverseNumber' with a comma ','
	// then the Collections.reverseOrder() to reverse the order of the numbers in the object
		Collections.sort(reverseNumbers,Collections.reverseOrder());
	
	// for loop created, integer variable 'numbers' was created, takes in the values from object
	// 'reverseNumbers', 'System.out.println(numbers)' displays the numbers
		for(int  numbers: reverseNumbers) {
			System.out.println(numbers);
		}
		

	}

}

// Result: 
//94
//81
//73
//66
//38
//26
//22