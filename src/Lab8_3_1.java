import java.util.Scanner;

public class Lab8_3_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] id = new int[10];
        int[] mid = new int[10];
        int[] finalscore = new int[10];
        int[] homework = new int[10];
        int[] score = new int[10];
        String[] firstname = new String[10];
        String[] lastname = new String[10];
        String[] grade = new String[10];

        for(int i =0;i < 10;i++){
            System.out.println("Student: "+(i+1));
            System.out.print("Enter ID : ");
            id[i] = input.nextInt();

            System.out.print("Enter firstname : ");
            firstname[i] = input.next();

            System.out.print("Enter lastname : ");
            lastname[i] = input.next();

            System.out.print("Enter Score midterm[30]: ");
            mid[i] = input.nextInt();
            System.out.print("Enter Score final[30]: ");
            finalscore[i] = input.nextInt();
            System.out.print("Enter Score homeowork[40]: ");
            homework[i] = input.nextInt();

            score[i] = mid[i] + finalscore[i] + homework[i];

            if (score[i] >= 80 && score[i] <= 100) {
                grade[i] = "A";
            }
            if (score[i] >= 70 && score[i] <= 79) {
                grade[i] = "B";
            }
            if (score[i] >= 60 && score[i] <= 69) {
                grade[i] = "C";
            }
            if (score[i] >= 50 && score[i] <= 59) {
                grade[i] = "D";
            }
            if (score[i] >= 0 && score[i] <= 49) {
                grade[i] = "F";
            }
            System.out.println();
        }
        System.out.println("--------------Grade Report --------------");
        for(int i = 0;i < 10;i++) {
            System.out.println("Student: "+(i+1));
            System.out.println("ID: " + id[i]);
            System.out.println("Name: " + firstname[i] + " " + lastname[i]);
            System.out.println("Midterm: " + mid[i]);
            System.out.println("Final: " + finalscore[i]);
            System.out.println("Homework: " + homework[i]);
            System.out.println("-----------------------------------------");
            System.out.println("Total: " + score[i]);
            System.out.println("Grade: " + grade[i]);
            System.out.println("-----------------------------------------");
            System.out.println();

        }
    }
}
