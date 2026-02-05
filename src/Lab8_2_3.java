public class Lab8_2_3 {
    public static void main(String[] args) {

        int n = 2;
        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Student: " + (i + 1));
            s[i].readData();
        }
        System.out.println("--------------Grade Report --------------");
        for (int i = 0; i < n; i++) {
            System.out.println("Student: " + (i + 1));
            s[i].findTotal();
            s[i].computGrade();
            s[i].showData();
        }
    }
}
