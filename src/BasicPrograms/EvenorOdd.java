package BasicPrograms;
import java.util.Scanner;

public class EvenorOdd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int a = s.nextInt();
        if (a % 2 == 0) {
            System.out.print(a + " is Even Number");
        } else {
            System.out.print(a + " is Odd Number");
        }
    }
}
