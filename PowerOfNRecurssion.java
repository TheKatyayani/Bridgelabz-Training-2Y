// write a program to write a power of a number

import java.util.Scanner;

class PowerOfNRecurssion {

    public static int Power(int n, int exp) {
        if (exp == 0) {
            return 1;
        }

        return Power(n, (exp - 1)) * n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int exp = sc.nextInt();

        System.out.println(Power(n, exp));
        sc.close();
    }
}