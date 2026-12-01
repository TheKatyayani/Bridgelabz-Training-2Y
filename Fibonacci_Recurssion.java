import java.util.Scanner;

public class Fibonacci_Recurssion {

    public static int Fibo(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return Fibo(n - 1) + Fibo(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print(Fibo(i) + " ");
        }

        sc.close();
    }
}
