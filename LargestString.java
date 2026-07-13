import java.util.*;
public class LargestString {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the size");
    int n=sc.nextInt();
    sc.nextLine();
    String str[]=new String[n];
    for(int i=0;i<str.length;i++){
        str[i]=sc.nextLine();
    }
    String largest=str[0];
    for(int i=0;i<str.length;i++){
          if(largest.compareTo(str[i])<0){
            largest=str[i];
          }
    }
    System.out.println(largest);
    sc.close();
    
}
}