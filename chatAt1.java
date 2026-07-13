import java.util.*;
public class chatAt1 {
    public static void Character(String str1){
        for(int i=0;i<str1.length();i++){
             System.out.print(str1.charAt(i) +" ");
        }
    }
    public void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String str1=sc.nextLine();
        Character(str1);
        sc.close();
    }
    
}
