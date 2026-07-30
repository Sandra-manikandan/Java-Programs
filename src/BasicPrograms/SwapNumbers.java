package BasicPrograms;
import java.util.*;

public class SwapNumbers {
    public static void main(String[] args){
        Scanner s =new Scanner(System.in);
        System.out.println("Enter two Numbers:");
        int a=s.nextInt();
        int b=s.nextInt();
        System.out.println("Numbers Before Swapping a:"+a+" b:"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("Numbers After Swapping a:"+a+" b:"+b);
    }
}
