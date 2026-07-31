package OOP;
class Human{
    void Eat()
    {
        System.out.println("Human Eats ");
    }
}
class p1 extends Human{
    void sound()
    {
        System.out.println("Human speaks");
    }
}
class p2 extends p1{
    void walks()
    {
        System.out.println("Human Walks");
    }
}
public class MultiLevelInheritance {
    public static void main(String[] args) {
        p2 demo=new p2();
        demo.Eat();
        demo.sound();
        demo.walks();

    }

}

