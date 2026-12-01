/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");

		
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		
	}
// i cannot believe i spent 8 minutes trying to figure out why this doesnt work, forgot to set the temp array to the real one smh
	public static void printArray(String[] arr){
for(int i = 0; i<arr.length;i++){
	System.out.println(arr[i]);
}
	}

	public static void leftShift(String [] arr){
String[] temp = new String[arr.length];
for(int i = 0;i<arr.length;i++){
if(i+1>arr.length-1){
	temp[i]=arr[0];
} else{
	temp[i]= arr[i+1];
}
}
for(int i = 0;i<arr.length;i++){
arr[i]=temp[i];
}
	}

	public static void leftShift(String [] arr, int num){
String[] temp = new String[arr.length];
for(int i = 0;i<arr.length;i++){
if(i+num>arr.length-1){
	temp[i]=arr[num+i-arr.length];
} else{
	temp[i]= arr[i+num];
}
}
for(int i = 0;i<arr.length;i++){
arr[i]=temp[i];
}
	}
}
