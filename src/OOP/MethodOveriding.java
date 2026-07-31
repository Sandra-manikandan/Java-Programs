package OOP;

class ExampleOveriding extends MethodOveriding{
    @Override
    void Demo(int a){
        System.out.println("OverRidden Method with One parameter:"+a);
    }
}
public class MethodOveriding {
    void Demo(int a){
        System.out.println("Method with One parameter:"+a);
    }


    public static void main(String[] args){
        MethodOveriding example=new MethodOveriding();
        example.Demo(5);
        MethodOveriding example1=new ExampleOveriding();
        example1.Demo(5);

    }
}

