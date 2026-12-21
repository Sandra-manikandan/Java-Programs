package SocketProgramming.MultiUserChat;
import java.util.*;
import java.io.*;
import java.net.*;

public class Server implements Runnable {

    ServerSocket ss;
    Socket s[];
    DataInputStream dis[] = new DataInputStream[20];
    DataOutputStream dos[]=new DataOutputStream[20];
    int n=0;
    Thread t[]=new Thread[20];

    Server() throws Exception{
        ss=new ServerSocket(5000);
        s=new Socket[20];
        while(true){

            s[n]=ss.accept();
            dos[n]= new DataOutputStream(s[n].getOutputStream());
            dis[n] = new DataInputStream(s[n].getInputStream());
            System.out.println("Client"+ n + "Connected");
            t[n]=new Thread(this);
            t[n].start();
            n++;

        }
    }
    public void run(){
        try{
        int id=0;
        for(int i=0;i<n;i++){

            if(t[i]==Thread.currentThread()){
                id=i;
                break;
            }
        }


        while(true) {

            String s1 = dis[id].readUTF();
            if (s1 == null) {
                break;
            }
            if (s1.equalsIgnoreCase("exit")) {

                System.out.println("Client" + id + "disConnected");
                break;

            }

            String msg = "Client" + id + ":"+ s1;
            System.out.println(msg);

            for (int i = 0; i < n; i++) {
                if (id != i) {
                    try {
                        dos[i].writeUTF(msg + "\n");
                    } catch (Exception e) {
                        System.out.println("Error" + e);
                    }
                }
            }
        }
        s[id].close();

    }catch (Exception e) {
            System.out.println("Error" + e);
        }
}

public static void main(String args[]) throws Exception{

        Server s=new Server();
    }
}
