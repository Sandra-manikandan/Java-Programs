package OOP;

abstract class Phone{
  abstract  void brand();
}

class PhoneExample extends Phone{
    void brand()
    {
        System.out.println("Iphone 17");
    }
}

public class AbstactClass {

    public static void main(String[] args){

            PhoneExample example=new PhoneExample();
            example.brand();
        
    }
}
