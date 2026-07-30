package BasicPrograms;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int num = sc.nextInt();
        System.out.println("Multiplication Table:");
       for(int i=1;i<=10;i++){
           System.out.println(i+"*"+num +"="+i*num);
       }

    }
}
