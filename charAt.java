import java.util.*;
public class charAt {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first string");
        String str1=sc.nextLine();
        System.out.println("Enter the Second string");
        String str2=sc.nextLine();
        String str3=(str1+" "+str2);
        System.out.println(str3);
        System.out.println(str3.charAt(5));
        sc.close();

    }
    
}
