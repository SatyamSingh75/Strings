import java.util.*;
public interface AssignmentQ1 {
    public static boolean isvowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            return true;
        }
        else{
            return false;
        }
    }
    public static int countvowel(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(isvowel(ch)){
                count++;
            }
        }
        return count;
    }
    public static void main(String args[]){
        Scanner sc =new Scanner (System.in);
        String str=sc.nextLine();
    System.out.println(countvowel(str));
     sc.close();
    }
}
