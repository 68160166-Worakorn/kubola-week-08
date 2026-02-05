public class Lab8_3_3 {
    public static void main(String[] args) {

        int n = 10;
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            students[i] = new Student();
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Student: " + (i + 1));
            students[i].readData();
            students[i].findTotal();
            students[i].computGrade();
            students[i].showData();
        }
    }
}
