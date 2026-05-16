import java.util.*;
public class pyramidpattern {
    public void pattern7(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < (n - i - 1); j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < (2 * i + 1); j++) {
                System.out.print("*");
            }
            for (int j = 0; j < (n - i - 1); j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] agrs) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter number of rows :");
        int num = sc.nextInt();
        pyramidpattern s = new pyramidpattern();
        s.pattern7(num);
    }
}