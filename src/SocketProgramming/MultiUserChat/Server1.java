package SocketProgramming.MultiUserChat;

import java.io.*;
import java.net.*;
import java.util.*;

public class Server1 implements Runnable {

    ServerSocket ss;
    Socket s[] = new Socket[20];
    DataOutputStream dos[] = new DataOutputStream[20];
    DataInputStream dis ;
    Thread t[] = new Thread[20];
    int n = 0;

    Server1() {
        try {
            ss = new ServerSocket(5000);
            while (true) {
                s[n] = ss.accept();
                dos[n] = new DataOutputStream(s[n].getOutputStream());
                t[n] = new Thread(this);
                t[n].start();
                n++;
            }
        } catch (Exception e) {
            System.out.println("Connection error");
        }

    }
    public void run(){
        int id=0;
        try{
            for(int i=0;i<n;i++){
                if(t[i]==Thread.currentThread()){
                    id=i;
                    break;
                }
            }
            dis=new DataInputStream(s[id].getInputStream());

            while(true){
                String s1= dis.readUTF();
                if(s1==null){
                    break;
                }
                if (s1.equalsIgnoreCase("exit")) {
                    System.out.println("Cliend"+id+"disconnected");
                    break;
                }

                String msg="Clinet"+id+s1;
                for(int i=0;i<n;i++){
                    if(i!=id){
                        try{
                            dos[i].writeUTF(msg + "\n");
                        }catch (Exception e) {
                            System.out.println("msg error");
                        }
                    }
                }
            }
        }catch (Exception e) {
            System.out.println("Connection error");
        }
    }

    public static void main(String args[]){

        Server1 server1=new Server1();
    }
}