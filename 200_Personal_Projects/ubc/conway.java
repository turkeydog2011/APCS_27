import pkg.*;
import java.util.*;
import java.util.Scanner;

class starter {
    //world size, which # of neighbors let cell live, revive 
    public static int size = 0;
    public static boolean[] live = new boolean[9];
    public static boolean[] revive = new boolean[9];
    //are the walls meat
    public static boolean livwal = false;

	public static void main(String args[]) {
         int gen = 0;
boolean pest = false;
boolean skip = false;
Scanner evil = new Scanner(System.in);
for(int i = 0; i<live.length; i++){
live[i]=false;
}
live[2] = true;
live[3] = true;

for(int i = 0; i<live.length; i++){
revive[i]=false;
}
revive[3] = true;
//for temporary testing code
boolean test = false;
boolean endless = false;
System.out.println("Would you like to learn the rules of conways game of life?");
String hack = evil.nextLine();
if(hack.equalsIgnoreCase("y")||hack.equalsIgnoreCase("yes")){
System.out.println("Conways game of life is a simple life simulator, each cell is alive or dead and live in generations");
System.out.println("Each generation, if a certain cell has less than 2 neighbors, then it dies from lonelyness");
System.out.println("If it has more than 3 neighbors, it dies from overcrowding");
System.out.println("However, if it has 2 neighbors, it keeps living, and if it has 3 nieghbors, it revives");
System.out.println("These simple rules make a really freaking cool life simulation");

}
if(hack.equalsIgnoreCase("test")){
    test=true;
}
boolean hick = true;
double time = 0.5;
String ran = "";
if(hack.equalsIgnoreCase("carykh")){
    System.out.println("Yoo ball knowledge");
        System.out.println("Ignt twin, what do you wanna change");
            while(hick){

        System.out.println("1. live number");
                System.out.println("2. revive number");
        System.out.println("3. living wall");
                        System.out.println("4. endless mode");
                System.out.println("5. generation time");

                                                System.out.println("6. quit");
                                                System.out.println("7. Preset 1");

                int hock = evil.nextInt();
                evil.nextLine();
                if(hock==1){
                    System.out.println("Current live cells are: ");
                    for(int i = 0; i<live.length;i++){
                        if(live[i]){
                            System.out.println(i);
                        }
                    }
                    System.out.println("What shall the new value be");
                    int love = evil.nextInt();
                    evil.nextLine();
                    live[love]=true;
                }
                  if(hock==2){
                    System.out.println("Current revive cells are: ");
                    for(int i = 0; i<revive.length;i++){
                        if(revive[i]){
                            System.out.println(i);
                        }
                    }
                    System.out.println("What shall the new value be");
                    int leve = evil.nextInt();
                    evil.nextLine();
                    revive[leve]=true;
                }
                if(hock==3){
                    livwal = !livwal;
                    if(livwal){
                    System.out.println("Living wall is on");
                    } else {
                        System.out.println("Living wall is off");
                    }
                }
                if(hock == 4){
                    endless = !endless;
                    if(endless){
                    System.out.println("endless world is on");
                    } else {
                        System.out.println("endless world is off");
                    }
                }
                if(hock == 5){
                    System.out.println("Generations last " + time + " seconds");
                    System.out.println("What shall new generation time be");
                    time = evil.nextDouble();
                    evil.nextLine();
                }
                if(hock==6){
                    hick = false;
                }
                if(hock==7){
endless = true;
size = 6;
ran = "ran";
skip = true;
System.out.println("Preset 1 active");
                }
    }
}
if(!skip){
System.out.println("what shall the world size be");
 size = evil.nextInt();
 if(!endless){
System.out.println("How many generations");
 gen = evil.nextInt();
evil.nextLine();
 }
System.out.println("Pestering?");
String pes = evil.nextLine();

if(pes.equalsIgnoreCase("y")||pes.equalsIgnoreCase("yes")){
pest = true;
}

System.out.println("Would you like to set it or randomize");
 ran = evil.nextLine();
}
int run = 0;
int world = (int)Math.pow(size,2);
//true = {}, false = []
boolean[] temp = new boolean[world];
boolean[] cells = new boolean[world];

if(ran.equalsIgnoreCase("set")){
    System.out.println("Which cells");
    String set = evil.nextLine();
    String[] sit = stringtocord(set);
    for(int i = 0; i<sit.length;i++){
        cells[cordtoint(sit[i])]=true;
    }
} else{
    for (int i = 0; i<cells.length;i++){
    cells[i] = testli();
 //   System.out.println(cells[i]);
}

}


while((run<gen||endless)&&!test){
System.out.println("Generation: " + (run +1));
//make top frame
Colors.print("  ","GREEN","RED");
for(int j = 0;j<size;j++){
Colors.print("  ","GREEN","RED");
    }
for(int i = 0; i<world; i++){
    //if at edge, start new line with frame
    if(i%size==0){
                Colors.print("  ","GREEN","RED");
        System.out.println();
                Colors.print("  ","GREEN","RED");

    }
    //print each cell
    pcolor(cells[i]);

}
//print bottom frame
Colors.print("  ","GREEN","RED");
System.out.println();

for(int j = 0;j<size+2;j++){
        Colors.print("  ","GREEN","RED");

    }
    System.out.println();
    // done print
    if(pest){
    System.out.println("Which cell you wanna check");
    String check = evil.nextLine();
    System.out.println(cordtoint(check));
    }
    //an IQ too high???6
for(int i = 0; i< world;i++){
    temp[i]=DEATH(nummates(cells, i), cells[i]);
}
for(int i = 0; i<world;i++){
    cells[i]=temp[i];
}
run++;
delay(time);
}
while(test){
    System.out.println("string to coord test");
    String coords = evil.nextLine();
    String[] tints = stringtocord(coords);
    for(int i=0;i<tints.length;i++){
        System.out.println(cordtoint(tints[i]));
    }
}
    }
     public static void pcolor(boolean a){
        if(a){
            Colors.print("[]", "WHITE", "WHITE");
        } else {
            Colors.print("  ",  "BLACK","BLACK");
        }
        
        
    }
    
//gives # of alive neightbors
    public static int nummates(boolean[] a, int i) {
        int mates = 0;
        int s = size;
        int w = s*s-1;
        int edge = 0;
        boolean left = true;
        boolean right = true;
        boolean up = true;
        boolean down = true;
        // if a boolean is true, then there is a cell in that corresponding direction, turns off like at a edge type shit
        if(i%s==0){
            left = false;
            if(livwal){
                edge = 2;
            }
        }
        if(i%s==(s-1)){
            right = false;
            if(livwal){
                edge = 2;
            }
        }
        if(i<s){
            up = false;
            if(livwal){
                edge = 2;
            }
        }
        if(i>w-s){
down = false;
if(livwal){
                edge = 2;
            }
        }
        if(!down&&!right){
            edge = 5;
        }
        if(!down&&!left){
            edge = 5;
        }
        if(!up&&!right){
            edge = 5;
        }
        if(!up&&!left){
            edge = 5;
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

        return mates+edge;
        
    }
    //checks if cell will live
    public static boolean DEATH(int a, boolean b){
        boolean d = false;
        boolean o = true;
for(int i = 0; i <8; i++){
    if(live[i]&&o){
if(a==i){
    d=b;
}
    }
    if(revive[i]){
        if(a==i){
            d=true;
            o=true;
        }
    }
}
return d;
    }
    //turns a string into a number of coords
    public static String[] stringtocord(String a){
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
    // turns coords into a # to be used 
    public static int cordtoint(String a){
        int s = size;
        String b = a.substring(0,1);
        String c = a.substring(2,3);
        if(Integer.valueOf(c)>s||Integer.valueOf(b)>s){
            return -5;
        } else{
        return ((Integer.valueOf(c)-1)*s+Integer.valueOf(b)-1);
        }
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
public static void delay(double count){
       try {
            Thread.sleep((int)(count*1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}