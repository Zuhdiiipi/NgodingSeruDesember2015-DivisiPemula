import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char c = sc.next().charAt(0);
        int d = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (n % 2 == 1 && (i == (n/2)+1) && (j == (n / 2) + 1)) {
                    System.out.print('*');
                } else if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print(d);
                } else {
                    System.out.print(c);
                }
            }
            System.out.println();
        }

    }
}
