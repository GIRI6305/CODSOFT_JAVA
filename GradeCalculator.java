import java.util.*;

class GradeCalculator
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String [] args)
    {
        // for user input 

        System.out.println("Enter Telugu marks out of 100 : ");
        int Telugu=sc.nextInt();

        System.out.println("Enter English marks out of 100 : ");
        int English=sc.nextInt();

        System.out.println("Enter Maths marks out of 100 : ");
        int Maths=sc.nextInt();

        System.out.println("Enter Physics marks out of 100 : ");
        int Physics=sc.nextInt();

        System.out.println("Enter Chemistry marks out of 100 : ");
        int Chemistry=sc.nextInt();

        // to add total sum

        int sum=Telugu + English + Maths + Physics + Chemistry;

        double average=sum/5.0;

        char grade;

        // for giving grade

         if(average >= 90)
            grade = 'A';
        else if(average >= 80)
            grade = 'B';
        else if(average >= 70)
            grade = 'C';
        else if(average >= 60)
            grade = 'D';
        else if(average >= 60)
            grade = 'D';
        else
            grade = 'F';

       System.out.println("Total sum is : "+ sum);
       System.out.println("Average percentage : "+ average);
       System.out.print("Grade : "+ grade);
    }

}