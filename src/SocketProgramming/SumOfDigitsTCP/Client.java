package SocketProgramming.SumOfDigitsTCP;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try
        {
            Socket s = new Socket("localhost",6001);
            Scanner sc= new Scanner(System.in);

            DataOutputStream dos=new DataOutputStream(s.getOutputStream());
            DataInputStream dis= new DataInputStream(s.getInputStream());

            System.out.println("Enter two number ");
            int a=sc.nextInt();
            int b= sc.nextInt();

            dos.writeInt(a);
            dos.writeInt(b);




            System.out.println("Sum = " + dis.readInt());
            s.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
