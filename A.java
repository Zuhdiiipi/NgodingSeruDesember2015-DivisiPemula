import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

    
        if (a < 50 || b < 50 || c < 50) {
            System.out.println("Tidak Lolos");
        }else if((a+b+c) < 200){
            System.out.println("Tidak Lolos");
        }else{
            System.out.println("Lolos");
        }
    }
}
