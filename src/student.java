import java.util.Scanner;

class Student {
    int id;
    String firstname;
    String lastname;
    int mid;
    int finalscore;
    int homework;
    int score;
    String grade = "";

    public void readData() {
        Scanner input = new Scanner(System.in);
        System.out.println("This program");
        System.out.print("Enter ID : ");
        id = input.nextInt();

        System.out.print("Enter firstname : ");
        firstname = input.next();

        System.out.print("Enter lastname : ");
        lastname = input.next();

        System.out.print("Enter Score midterm[30]: ");
        mid = input.nextInt();
        System.out.print("Enter Score final[30]: ");
        finalscore = input.nextInt();
        System.out.print("Enter Score homeowork[40]: ");
        homework = input.nextInt();
        System.out.println();
    }
    public void findTotal(){
        score = mid+finalscore+homework;
    }
    public void computGrade(){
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
    }
    public void showData(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+firstname+" "+ lastname);
        System.out.println("Midterm: "+mid);
        System.out.println("Final: "+finalscore);
        System.out.println("Homework: "+homework);
        System.out.println("-----------------------------------------");
        System.out.println("Total: "+score);
        System.out.println("Grade: "+grade);
        System.out.println("-----------------------------------------");
        System.out.println();
    }
}