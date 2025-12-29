import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Expect first an integer n (number of elements), then n integers
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        if (n < 0) n = 0;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            if (!sc.hasNextInt()) {
                // missing input: treat remaining as zeros and stop reading
                arr[i] = 0;
            } else {
                arr[i] = sc.nextInt();
            }
        }
        sc.close();

        // Use a separate function to compute and print the output
        printMultiplesCount(arr);
    }

    /**
     * Counts how many numbers in the given array are multiples of each d in 1..9
     * and prints the result in format: {1: x, 2: y, ..., 9: z}
     */
    public static void printMultiplesCount(int[] nums) {
        int[] counts = new int[10]; // index 1..9 used
        if (nums != null) {
            for (int v : nums) {
                for (int d = 1; d <= 9; d++) {
                    if (v % d == 0) counts[d]++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int d = 1; d <= 9; d++) {
            sb.append(d).append(": ").append(counts[d]);
            if (d < 9) sb.append(", ");
        }
        sb.append("}");

        System.out.println(sb.toString());
    }
}
