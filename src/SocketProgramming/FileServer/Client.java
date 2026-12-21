package SocketProgramming.FileServer;

import java.util.*;
import java.net.*;
import java.io.*;

public class Client {

    Client(){
        try{
            Socket s=new Socket("localhost",5000);
            DataOutputStream dos=new DataOutputStream(s.getOutputStream());
            DataInputStream dis =new DataInputStream(s.getInputStream());

            System.out.println("Enter filename:");
            Scanner sc=new Scanner(System.in);
            String filename=sc.nextLine();
            long pid=dis.readLong();
            System.out.println(pid);
            dos.writeUTF(filename);
            System.out.println(dis.readUTF());
            while (true) {
                char ch=dis.readChar();
                if(ch==(char)-1){
                    break;
                }
                System.out.print(ch);
            }

        } catch (Exception e) {
            System.out.println("Error");
        }
    }

    public static void main(String args[]){
        Client c=new Client();
    }
}
