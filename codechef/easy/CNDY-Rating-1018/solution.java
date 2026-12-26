import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int k = 0; k < t; k++) {

            int n = sc.nextInt();
            int[] a = new int[2 * n];

            for (int i = 0; i < 2 * n; i++) {
                a[i] = sc.nextInt();
            }

            int candy = 0;

            for (int i = 0; i < 2 * n; i++) {

                int count = 0;

                for (int j = 0; j < 2 * n; j++) {

                    if (a[i] == a[j]) {
                        count++;
                    }
                }

                if (count > 2) {
                    candy = 1;
                    break;
                }
            }

            if (candy == 0) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        sc.close();
    }
}