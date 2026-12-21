package SocketProgramming.MultiUserChat;
import java.util.*;
import java.net.*;
import java.io.*;

public class Client {

    Socket s;
    DataOutputStream dos;
    DataInputStream dis;

    Client() throws Exception{
        s=new Socket("localhost",5000);
        dos=new DataOutputStream(s.getOutputStream());
        dis=new DataInputStream(s.getInputStream());

        System.out.println("Connected to Server");
        Thread t=new Thread(new Runnable() {
            @Override
            public void run() {
                try{
                        String s1=dis.readUTF();
                        System.out.println(s1);

                }catch (Exception e) {
                    System.out.println("Disconnected from Server");
                }
            }
        });

        t.start();

        Scanner sc=new Scanner(System.in);

        while(true){

            String msg=sc.nextLine();
            dos.writeUTF(msg);
            if (msg.equalsIgnoreCase("exit")) {
                break;
            }
        }
    }

    public static void main(String args[]) throws Exception {
        Client c = new Client();
    }
}
