/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
Scanner evil = new Scanner(System.in);
System.out.println("Gimme something");
String blech = evil.nextLine();
String temp = "";
int space = 0;
//remove end spaces
while(blech.substring(blech.length()-1,blech.length()).equalsIgnoreCase(" ")) {
blech = blech.substring(0,blech.length()-1);
}
//get # of spaces
for(int i = 0; i<blech.length(); i++){
	if(blech.substring(i,i+1).equalsIgnoreCase(" ")){
		space++;
	}
}
System.out.println(space);
for(int i = 0; i < 2; i++){
temp =  blech.substring(0,blech.indexOf(" "))+temp;
blech = blech.substring(blech.indexOf(" "),blech.length()-1);
}
System.out.println(temp);
		
	}
}
