import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int count = 1;

            System.out.print("");

            for (int i = 1; i < n; i++) {
                if (a[i] != a[i - 1]) {
                    count++;
                }
            }

            System.out.println(count);

            System.out.print(a[0] + " ");

            for (int i = 1; i < n; i++) {
                if (a[i] != a[i - 1]) {
                    System.out.print(a[i] + " ");
                }
            }

            System.out.println();

            t--;
        }

        sc.close();
    }
}