import java.util.*;
public  class PalindromeChecker{
   public static void main(String args[]){
        System.out.print("Enter a Word or Phrase :");
        Scanner sc=new Scanner(System.in);
        String input=sc.nextLine().toUpperCase();
        String reverse=new StringBuilder(input).reverse().toString();
        if(input.equals(reverse)){
            System.out.println("The input is a Palindrome.");
        } else {
            System.out.println("The input is not a Palindrome.");
        }
    }
}