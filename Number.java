import java.util.*;
public class Solutions {
    public static  void main(String[] args){
        Scanner sc = new  Scanner(System.in);
       System.out.print("Enter number: ");
       int num = sc.nextInt();
       if(num>0){
              System.out.println(num + " is a positive number.");
         }
         else if(num<0){
              System.out.println(num + " is a negative number.");
         }
         else{
              System.out.println("The number is zero.");
       }
    }}
