package BasicPrograms;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int num = sc.nextInt();
        int digits,sum=0;
        while (num > 0) {
            digits = num % 10;
            sum+=digits;
            num=num/10;
        }
        System.out.println("Sum of Digits:"+sum);
    }
}
