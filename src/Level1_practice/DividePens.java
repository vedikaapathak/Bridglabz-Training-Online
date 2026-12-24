package Level1_practice;
public class DividePens {
    public static void main(String[] args) {
        int total_pens= 14;
        int students= 3;

        int pens_per_student= total_pens/students;
        int remaining= total_pens % students;
        System.out.println("The Pen Per Student is " + pens_per_student + " and the remaining pen not distributed is " + remaining);
    }
}
