package Level1_practice;
public class UniversityFee{
    public static void main(String[] args) {
        double fee= 125000;
        double discount_percent= 10;

        double discount = (fee * discount_percent)/100.0;
        double final_fee = fee - discount;
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + final_fee);
    }
}
