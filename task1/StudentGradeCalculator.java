import java.util.*;
public class StudentGradeCalculator{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter no.of Subjects :");
        int n=sc.nextInt();
        int[] marks=new int[n];
        for (int i=0;i<n;i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<n;i++){
            total+=marks[i];
        }
        double avg=(double)total/n;
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + avg);    
    }
}