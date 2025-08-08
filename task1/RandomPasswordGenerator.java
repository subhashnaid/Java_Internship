import java.util.*;
public class RandomPasswordGenerator{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENter length of the password :");
        int len=sc.nextInt();
        String uppercase="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercase="abcdefghijklmnopqrstuvwxyz";
        String numbers="1234567890";
        String special = "~`!@#$%^&*()_+=-[]{}\':<>?,./";
        String combo=uppercase+lowercase+numbers+special;
        StringBuilder password=new StringBuilder();
        Random rd=new Random();
        for(int i=0;i<len;i++){
             int index = rd.nextInt(combo.length());
            password.append(combo.charAt(index));
        }
        System.out.println("Generated Password: " + password.toString());

        
         }
}