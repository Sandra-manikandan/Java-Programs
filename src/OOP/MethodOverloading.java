package OOP;

public class MethodOverloading {

    void Demo(int a){
        System.out.println("Method with One parameter:"+a);
    }

    void Demo(int a,int b){
        System.out.println("Method with Two parameter:"+a+","+b);
    }
    void Demo(long a){
        System.out.println("Method with One parameter but diff type:"+a);
    }

    public static void main(String[] args){
         MethodOverloading example=new MethodOverloading();
         example.Demo(5);
         example.Demo(5L);
         example.Demo(2,3);
    }
}
