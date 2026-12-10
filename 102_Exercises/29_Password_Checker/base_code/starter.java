import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.
int[] stregth = new int[count];
int rule0 = 0;
int rule1 = 0;
int rule2 = 0;
int rule3 = 0;
Scanner evil = new Scanner(System.in);

        //Reading each line of the file using Scanner class
		int p = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[p] = line;
			p++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
for(int i = 0; i<passwords.length;i++){
if(passwords[i].length()>7){
stregth[i]=1;
}
 if(passwords[i].length()<=7&&(passwords[i].contains("!")||passwords[i].contains("@")||passwords[i].contains("#")||passwords[i].contains("$")||passwords[i].contains("%")||passwords[i].contains("^")||passwords[i].contains("&")||passwords[i].contains("*"))){
stregth[i]=2;
}
 if(passwords[i].length()>7&&(passwords[i].contains("!")||passwords[i].contains("@")||passwords[i].contains("#")||passwords[i].contains("$")||passwords[i].contains("%")||passwords[i].contains("^")||passwords[i].contains("&")||passwords[i].contains("*"))){
stregth[i]=3;
 }
 if(stregth[i]==0){
    rule0++;
 }
 if(stregth[i]==1){
    rule1++;
 }
 if(stregth[i]==2){
    rule2++;
 }
 if(stregth[i]==3){
    rule3++;
 }

}
System.out.println("Which level strength password would you like to see?");
int lev = evil.nextInt();
evil.nextLine();
if(lev==0){
for(int i = 0; i<passwords.length;i++){
    if(stregth[i]==0){
        System.out.println(passwords[i]);
    }
}	
System.out.println("There are " + rule0 + " Passwords with strength 0:");

}
if(lev==1){

for(int i = 0; i<passwords.length;i++){
    if(stregth[i]==1){
        System.out.println(passwords[i]);
    }
}
System.out.println("There are " + rule1 +" Passwords with strength 1:");

}
if(lev==2){

for(int i = 0; i<passwords.length;i++){
    if(stregth[i]==2){
        System.out.println(passwords[i]);
    }
}
System.out.println("There are " + rule2 +" Passwords with strength 2:");

}
if(lev==3){

for(int i = 0; i<passwords.length;i++){
    if(stregth[i]==3){
        System.out.println(passwords[i]);
    }
}
System.out.println("There are " + rule3 +" Passwords with strength 3:");

}	
	}
}
