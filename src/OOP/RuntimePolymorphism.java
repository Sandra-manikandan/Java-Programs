package OOP;
class A {
    void show() {
        System.out.println("Inside Class A");
    }
}

class B extends A {
    @Override
    void show() {
        System.out.println("Inside Class B");
    }
}

class C extends A {
    @Override
    void show() {
        System.out.println("Inside Class C");
    }
}

public class RuntimePolymorphism {
    public static void main(String[] args) {

        A obj = new A();
        obj.show();

        A obj1 = new B();
        obj1.show();

        A obj2 = new C();
        obj2.show();
    }
}