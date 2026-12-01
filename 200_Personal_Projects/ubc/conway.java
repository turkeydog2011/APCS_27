import pkg.*;
import java.util.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
Scanner evil = new Scanner(System.in);
System.out.println("Would you like to learn the rules of conways game of life?");
System.out.println("what shall the world size be");
int size = evil.nextInt();
System.out.println("How many generations");
int gen = evil.nextInt();
evil.nextLine();
int run = 0;
int world = (int)Math.pow(size,2);
//true = {}, false = []
boolean[] cells = new boolean[world];
boolean[] temp = new boolean[world];
for (int i = 0; i<cells.length;i++){
    cells[i] = testli();
    System.out.println(cells[i]);
}
while(run<gen){

//make top frame
Colors.print("( )","GREEN","BRIGHT_RED");
for(int j = 0;j<size;j++){
Colors.print("( )","GREEN","BRIGHT_RED");
    }
for(int i = 0; i<world; i++){
    //if at edge, start new line with frame
    if(i%size==0){
                Colors.print("( )","GREEN","BRIGHT_RED");
        System.out.println();
                Colors.print("( )","GREEN","BRIGHT_RED");

    }
    //print each cell
    pcolor(cells[i]);

}
//print bottom frame
Colors.print("( )","GREEN","BRIGHT_RED");
System.out.println();

for(int j = 0;j<size+2;j++){
        Colors.print("( )","GREEN","BRIGHT_RED");

    }
    System.out.println();
    // done print
    System.out.println("Which cell you wanna check");
    String check = evil.nextLine();
    System.out.println(cordtoint(check, size));
    //an IQ too high???6
for(int i = 0; i< world;i++){
    temp[i]=DEATH(nummates(cells, i, size), cells[i]);
}
for(int i = 0; i<world;i++){
    cells[i]=temp[i];
}
run++;
delay(1);
}
    }
     public static void pcolor(boolean a){
        if(a){
            Colors.print("{ }", "BRIGHT_BLACK", "BRIGHT_WHITE");
        } else {
            Colors.print("[ ]",  "BRIGHT_BLACK","BRIGHT_BLACK");
        }
        
        
    }
    
//gives # of alive neightbors
    public static int nummates(boolean[] a, int i, int s) {
        int mates = 0;
        int w = s*s-1;
        boolean left = true;
        boolean right = true;
        boolean up = true;
        boolean down = true;
        // if a boolean is true, then there is a cell in that corresponding direction, turns off like at a edge type shit
        if(i%s==0){
            left = false;
        }
        if(i%s==(s-1)){
            right = false;
        }
        if(i<s){
            up = false;
        }
        if(i>w-s){
down = false;
        }
        //if there is a cell there, if so then add 1 to neigbhors
        if(down){
if(a[i+s]==true){
    mates++;
}
        }
         if(down&&right){
if(a[i+s+1]==true){
    mates++;
}
        }
         if(down&&left){
if(a[i+s-1]==true){
    mates++;
}
         }
if(up){
if(a[i-s]==true){
    mates++;
}
        }
         if(up&&right){
if(a[i-s+1]==true){
    mates++;
}
        }
         if(up&&left){
if(a[i-s-1]==true){
    mates++;
}
        }
        if(left){
            if(a[i-1]==true){
                mates++;
            }
        }
        if(right){
            if(a[i+1]==true){
                mates++;
            }
        }

        return mates;
        
    }
    //checks if cell will live
    public static boolean DEATH(int a, boolean b){
if(a==3){
    return true;
} else if (a==2){
    return b;
} else {
    return false;
}
    }
    // turns coords into a # to be used 
    public static int cordtoint(String a, int s){
        String b = a.substring(0,0);
        String c = a.substring(1,2);
        return ((Integer.valueOf(c)-1)*s+Integer.valueOf(b)-1);
    }
    //why the fuck did i make a whole method for this
    public static boolean testli(){
            int bling = (int)(Math.random()*2);
            if(bling==0) {
                return false;
            } else{
                return true;

            }
}
// lol stolen
public static void delay(int count){
        for (int i = 0; i < count; i++) {
		//	System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}