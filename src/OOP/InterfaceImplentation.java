package OOP;

interface Vehicle{

    void bike();
}
public class InterfaceImplentation implements Vehicle {

   public void bike(){
        System.out.println("Bike");
    }
    public static void main(String[] args){

        Vehicle v1=new InterfaceImplentation();
        v1.bike();
    }

}
