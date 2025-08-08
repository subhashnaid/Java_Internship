import java.util.*;
public class TemperatureConverte{
    public static void main(String args[]){
        System.out.println("Enter temperature : ");
        Scanner sc=new Scanner(System.in);
        double temp=sc.nextDouble();
        System.out.println("Enter the units (C/F) :");
         char unit = sc.next().toUpperCase().charAt(0);
        // char unit=sc.next().toUpperCase().charAt(0);
        if(unit=='C'){
            double f=(9.0/5.0)*temp+32;
            System.out.println("Temperature in Fehrenheit :"+f);
        }
        else if(unit=='F'){
            double c=(5.0/9.0)*(temp-32);
            System.out.println("Temperature in Celsius :"+c);
        }
        else{
            System.out.println("Invalid unit! Please enter 'C' for Celsius or 'F' for Fahrenheit.");
        }

    }
}