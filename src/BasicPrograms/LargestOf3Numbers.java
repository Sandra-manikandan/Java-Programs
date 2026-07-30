package BasicPrograms;
import java.util.*;

public class LargestOf3Numbers {
    public static  void main(String[] args){
        Scanner s =new Scanner(System.in);
        System.out.println("Enter three Numbers:");
        int a=s.nextInt();
        int b=s.nextInt();
        int c=s.nextInt();
        if(a>b && a>c){
            System.out.println("Lragest Number is:"+a);
        }
        else if(b>c){
            System.out.println("Lragest Number is:"+b);
        }
        else {
            System.out.println("Lragest Number is:"+c);
        }
    }
}
