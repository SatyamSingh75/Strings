
import java.util.Scanner;

public class AssignmentQ4 {

    public static boolean isAnagram(String str1,String str2){
        int count[]=new int[26];
        int n1=str1.length();
        int n2=str2.length();
        if(n1!=n2){
            return false;
        }
        for(int i=0;i<n1;i++){
            count[str1.charAt(i)-'a']++;
            count[str2.charAt(i)-'a']--;
        }
for(int i=0;i<26;i++){
    if(count[i]!=0){
        return false;
    }
}
    return true;
}
    



    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first string ");
        String str1=sc.nextLine();
        System.out.println("enter the second string ");
        String str2=sc.nextLine();
System.out.println(isAnagram(str1,str2));
sc.close();
    }
}
