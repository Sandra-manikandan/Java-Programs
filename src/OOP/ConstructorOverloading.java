package OOP;

class Demo{
    Demo(int a){
        System.out.println("Constructor with One Parameter:"+a);
    }
    Demo(long a){
        System.out.println("Constructor with One Paramete and diff type:"+a);
    }
    Demo(int a,int b){
        System.out.println("Constructor with two Parameter:"+a+","+ b);
    }
}
public class ConstructorOverloading {
    public static void main(String[] args){
        Demo d1=new Demo(5);
        Demo d2=new Demo(58586974L);
        Demo d3=new Demo(2,3);

    }
}
