public class Program3 {
        public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        if (!sc.hasNextInt()) {
           
            sc.close();
            return;
        }

        int a = sc.nextInt();
        int n = (a % 2 == 0) ? a - 1 : a;
        if (n <= 0) {
            sc.close();
            return; 
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            int odd = 2 * i - 1;
            sb.append(odd);
            if (i < n) sb.append(", ");
        }

        System.out.println(sb.toString());
        sc.close();
    }
}
