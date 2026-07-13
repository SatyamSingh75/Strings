import java.util.*;
public class ShortestDistanceInDirection {
    public static float shortest(String str){
      int x=0;
      int y=0;
      for(int i=0;i<str.length();i++){
        char dir=str.charAt(i);
        if(dir=='E'){
            x++;
        }
        else if(dir=='W'){
            x--;
        }
       else if(dir=='N'){
            y++;
        }
        else{
            y--;
        }
    }
        int X=x*x;
        int Y=y*y;
      
      return (float)Math.sqrt(X+Y);
    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the direction");
        String str=sc.nextLine();
       System.out.println(shortest(str));
       sc.close();

    }
    
}
