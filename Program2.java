import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }
        int a = sc.nextInt();
        sc.close();

        if (a <= 0) {
            System.out.println(); 
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a; i++) {
            int val = 2 * i + 1; 
            sb.append(val);
            if (i != a - 1) sb.append(", ");
        }

        System.out.println(sb.toString());
    }
}
