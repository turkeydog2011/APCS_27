/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.*;
import java.io.*; 
class starter {
	public static void main(String args[]) {
		Scanner evil = new Scanner(System.in);
      System.out.println("What will you translate into pig latin?");
      String pig = evil.nextLine();
System.out.println(cvfind(pig));
String[] tist = strigword(pig);
System.out.println("Original: " + pig);
System.out.print("Tranlated: ");

for(int i = 0; i<tist.length;i++){
System.out.print(piglatin(tist[i])+ " ");
}
System.out.println();
	}
   public static int cvfind(String a){
if(a.substring(0,1).equalsIgnoreCase("a")||a.substring(0,1).equalsIgnoreCase("e")||a.substring(0,1).equalsIgnoreCase("i")||a.substring(0,1).equalsIgnoreCase("o")||a.substring(0,1).equalsIgnoreCase("u")){
   return 0;
} else if(a.substring(0,1).equalsIgnoreCase("b")||a.substring(0,1).equalsIgnoreCase("c")||a.substring(0,1).equalsIgnoreCase("d")||a.substring(0,1).equalsIgnoreCase("f")||a.substring(0,1).equalsIgnoreCase("g")||a.substring(0,1).equalsIgnoreCase("h")||a.substring(0,1).equalsIgnoreCase("j")||a.substring(0,1).equalsIgnoreCase("k")||a.substring(0,1).equalsIgnoreCase("l")||a.substring(0,1).equalsIgnoreCase("m")||a.substring(0,1).equalsIgnoreCase("n")||a.substring(0,1).equalsIgnoreCase("p")||a.substring(0,1).equalsIgnoreCase("q")||a.substring(0,1).equalsIgnoreCase("r")||a.substring(0,1).equalsIgnoreCase("s")||a.substring(0,1).equalsIgnoreCase("t")||a.substring(0,1).equalsIgnoreCase("v")||a.substring(0,1).equalsIgnoreCase("w")||a.substring(0,1).equalsIgnoreCase("x")||a.substring(0,1).equalsIgnoreCase("y")||a.substring(0,1).equalsIgnoreCase("z")){
   return 1;
} else{
   return 2;
}
   }
    public static String[] strigword(String a){
        int space = 0;
        //get # spaces
        for(int i = 0; i<a.length();i++){
if(a.substring(i,i+1).equals(" ")){
    space++;
}
        }
        // working, fixed
        String[] sp = new String[space+1];
        int ind = 0;
        //int please = a.length();
        //forgor indexof :skull emoji:
for(int i = 0; i<space;i++){
sp[i]=a.substring(0, a.indexOf(" "));
a = a.substring(a.indexOf(" ")+1);

ind++;
    }
    sp[ind]=a;
            return sp;

}
public static String piglatin(String a){
   String p = a;
   if(a.length()>1){
   if(cvfind(a.substring(0, 1))==1&&cvfind(a.substring(1, 2))==0){
      p = a.substring(1, a.length())+"-"+a.substring(0,1)+"ay";
   }
   }
   if(cvfind(a.substring(0, 1))==0){
      p = a +"-way";
   }
   if(cvfind(a.substring(0, 1))==1&&cvfind(a.substring(1, 2))==1){
      p = a.substring(2, a.length())+"-"+a.substring(0,2)+"ay";
   }
   

   return p;
}
}
