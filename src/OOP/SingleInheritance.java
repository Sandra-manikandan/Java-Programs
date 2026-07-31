package OOP;
class Animal{
    void Dog()
    {
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal{
    void cat()
    {
        System.out.println("Cat Meows");
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        Cat mycat = new Cat();
        mycat.Dog();
        mycat.cat();
    }

}

