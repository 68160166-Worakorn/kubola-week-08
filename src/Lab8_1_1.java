import java.util.Scanner;

public class Lab8_1_1 {
    public static void main(String[] args){
        String grade = "";
        Scanner input = new Scanner(System.in);

        System.out.print("Enter ID : ");
        int id = input.nextInt();

        System.out.print("Enter firstname : ");
        String firstname = input.next();

        System.out.print("Enter lastname : ");
        String lastname = input.next();

        System.out.print("Enter Score midterm[30]: ");
        int mid = input.nextInt();
        System.out.print("Enter Score final[30]: ");
        int finalscore = input.nextInt();
        System.out.print("Enter Score homeowork[40]: ");
        int homework = input.nextInt();

        int score = mid+finalscore+homework;

        if (score >= 80 && score <= 100){
            grade = "A";
        }
        if (score >= 70 && score <= 79){
            grade = "B";
        }
        if (score >= 60 && score <= 69){
            grade = "C";
        }
        if (score >= 50 && score <= 59){
            grade = "D";
        }
        if (score >= 0 && score <= 49){
            grade = "F";
        }
        System.out.println("--------------Grade Report --------------");
        System.out.println("ID: "+id);
        System.out.println("Name: "+firstname+" "+ lastname);
        System.out.println("Midterm: "+mid);
        System.out.println("Final: "+finalscore);
        System.out.println("Homework: "+homework);
        System.out.println("-----------------------------------------");
        System.out.println("Total: "+score);
        System.out.println("Grade: "+grade);
        System.out.println("-----------------------------------------");


    }
}
