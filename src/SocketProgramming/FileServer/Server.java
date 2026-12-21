package SocketProgramming.FileServer;

import java.util.*;
import java.net.*;
import java.io.*;

public class Server {

    Server() {
        ServerSocket ss ;
        try
        {
            ss = new ServerSocket(5000);
            Socket s = ss.accept();
            DataInputStream dis= new DataInputStream(s.getInputStream());
            DataOutputStream dos=new DataOutputStream(s.getOutputStream());

            Thread t=new Thread(){
                public void run(){
                    try{
                    long pid=ProcessHandle.current().pid();
                    dos.writeLong(pid);

                    String FileName=dis.readUTF();
                    File file =new File(FileName);

                        if (!file.exists()) {
                            dos.writeUTF("File not Opened");
                            return;
                        }else{
                            dos.writeUTF("File opened");
                        }
                        FileReader fr=new FileReader(FileName);

                        int ch;
                        while((ch=fr.read())!=-1){
                            dos.writeChar(ch);
                        }
                        dos.writeChar(-1);
                        fr.close();
                        } catch (Exception e) {
                        System.out.println("Error");
                    }

                }

            };
            t.start();

        }catch (Exception e) {
            System.out.println("Error");
        }
    }

    public static void main(String args[]){

        Server s=new Server();
    }
}
