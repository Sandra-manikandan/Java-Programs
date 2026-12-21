package SocketProgramming.SumOfDigitsTCP;
import java.io.*;
import java.net.*;
public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(6001);
            System.out.println("Server Started...");
            System.out.println("Waiting for client...");
            Socket s = ss.accept();

            DataOutputStream dos=new DataOutputStream(s.getOutputStream());
            DataInputStream dis= new DataInputStream(s.getInputStream());

            int a= dis.readInt();
            int b=dis.readInt();

            System.out.println("Sum = " + (a + b));
            s.close();
            ss.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
