package OOP;

class EncapsulationDemo{
    private  String name;
    private String dept;

    void SettersDemo(String name,String dept){
        this.name=name;
        this.dept=dept;
    }

    String gettersDemo()
    {
        return name;
    }

    String gettersDemo1()
    {
        return dept;
    }
}
public class Encapsulation {

    public static void main(String[] args){

        EncapsulationDemo d1=new EncapsulationDemo();
        d1.SettersDemo("sandra","cs");
        String  name=d1.gettersDemo();
        String dept=d1.gettersDemo1();
        System.out.println("Name: "+name + "  Dept: " + dept);
    }
}
