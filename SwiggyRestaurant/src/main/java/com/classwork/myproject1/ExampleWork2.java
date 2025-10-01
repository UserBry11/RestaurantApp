package main.java.com.classwork.myproject1;

import java.util.Arrays;

public class ExampleWork2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//create array of 20 numbers to find out 
		//the 2nd largest number in that array.
		
		int[] theArray = new int[] {1,2,33,4,5,6,7,8,9,10,11,12,13,14,16,17,18,19,20};
//		int outerNumber;
//		int innerNumber;
//		
//		for(int index = 0; index < theArray.length - 1; index++) {
//			outerNumber = theArray[index];
//			for(int jndex = index + 1; jndex < theArray.length - 1; jndex++) {
//				innerNumber = theArray[jndex];
//				if(outerNumber < innerNumber) {
//					
//				}
//			}
//		}
//		
		
		Arrays.sort(theArray);
		System.out.println(theArray[theArray.length - 2]);
		System.out.println(Arrays.toString(theArray));
		
	}

}
