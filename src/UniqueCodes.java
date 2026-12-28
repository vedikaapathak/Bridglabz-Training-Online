import java.util.*;
public class UniqueCodes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Shelf A: ");
        int n = sc.nextInt();
        int[] shelfA = new int[n];

        System.out.print("Enter sorted codes for A: ");
        for (int i = 0; i < n; i++) {
            shelfA[i] = sc.nextInt();
        }
        System.out.print("Enter size of Shelf B: ");
        int m = sc.nextInt();
        int[] shelfB = new int[m];

        System.out.print("Enter sorted codes for B: ");
        for (int j = 0; j < m; j++) {
            shelfB[j] = sc.nextInt();
        }
        List<Integer> unique= new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < n && j < m) {
            if (shelfA[i] < shelfB[j]) {
                i++;
            } else if (shelfA[i] > shelfB[j]) {
                j++;
            } else {
                if (unique.isEmpty() || unique.get(unique.size() - 1) != shelfA[i]) {
                    unique.add(shelfA[i]);
                }
                i++;
                j++;
            }
        }
        System.out.println("Unique Shared Codes: " + unique);
        sc.close();
    }
}
