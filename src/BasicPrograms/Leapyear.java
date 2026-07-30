package BasicPrograms;

import java.util.Scanner;

public class Leapyear {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a year:");
        int a = s.nextInt();
        if((a%4==0 && a%100!=0) || a%400==0)
        {
            System.out.println(a+" Year is Leap year");
        }
        else {
            System.out.println(a+" Year is not a Leap year");
        }
    }
}
