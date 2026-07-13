import java.util.*;

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str="Satyam";
        String str1="Satyam";
        String str2=new String("Satyam");
        if(str==str1){
            System.out.println("String is true");
        }
        else{
            System.out.println("String is not true");
        }
        if(str==str2){
            System.out.println("String is true");
        }
        else{
            System.out.println("String is not true");
        }
        // if we want str==str2 then we have to use .equal function
        if(str.equals(str2)){
            System.out.println("String is true");
        }
        else{
            System.out.println("String is not true");
        }
        sc.close();
    }
    

