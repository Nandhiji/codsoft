
import java.util.Scanner;

class Task2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the marks:" + "1.tamil\n2.english\n3.maths\n4.science\n5.social");
        int tamil = sc.nextInt();
        int english = sc.nextInt();
        int maths = sc.nextInt();
        int science = sc.nextInt();
        int social = sc.nextInt();

        int total = tamil + english + maths + science + social;
        System.out.println("total marks: " + total);
        double percentage = (total / 5.0);
        if (percentage >= 90) {
            System.out.println("grade: A");
        } else if (percentage >= 80) {
            System.out.println("grade: B");
        } else if (percentage >= 70) {
            System.out.println("grade: C");
        } else if (percentage >= 60) {
            System.out.println("grade: D");
        } else {
            System.out.println("grade: F");
        }

        System.out.println("percentage: " + percentage);
    }
