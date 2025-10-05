import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> neg = new ArrayList<>();
        ArrayList<Integer> nol = new ArrayList<>();
        ArrayList<Integer> pos = new ArrayList<>();
        int a;
        for (int i = 0; i < n; i++) {
            a = sc.nextInt();
            if (a > 0) {
                pos.add(a);
            } else if(a < 0) {
                neg.add(a);
            }else{
                nol.add(a);
            }
        }

        for (Integer integer : neg) {
            System.out.println(integer);
        }
        for (Integer integer : nol) {
            System.out.println(integer);
        }
        for (Integer integer : pos) {
            System.out.println(integer);
        }

    }
}
