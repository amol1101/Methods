//find strong number
// 145 = 1! + 2! + 3! == 145 then strong 

import java.util.Scanner;

class StrongNum {
    static boolean isStrong(int n) {
        int dup = n;
        int sum = 0;

        while (n > 0) {
            int last = n % 10;
            int fact = 1;

            for (int i = last; i >= 1; i--) {
                fact = fact * i;
            }

            sum = sum + fact;
            n /= 10;
        }

        return sum == dup; 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        

        String msg = isStrong(num) ? "Strong Num" : "Not a Strong Num";
        System.out.println(msg);
    }
}
