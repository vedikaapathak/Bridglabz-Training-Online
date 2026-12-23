/* to find percentage we will add the three marks, divide by 3  and divide percentage by 10 to get score
then assign fail if any marks is below 40 or if score < 4, this will prevent a high avg from hiding a failed subject
then check if score >= 8.5 and all three marks are >= 50. If score >= 8.5 but one subject is in the 40 to 49 range,
execution will naturally fall through to the first Division that is score >= 6.0 and then finally pass
*/
import java.util.Scanner;
public class UniversityScore{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double m1 = sc.nextDouble();
        double m2 = sc.nextDouble();
        double m3 = sc.nextDouble();
        double pct = (m1 + m2 + m3) / 3.0;
        double score = pct / 10.0;
        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }
        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s\n", pct, score, standing);
        sc.close();
    }
}
