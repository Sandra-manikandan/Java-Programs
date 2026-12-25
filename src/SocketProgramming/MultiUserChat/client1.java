package SocketProgramming.MultiUserChat;
import java.net.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class client1 extends Frame implements ActionListener {

    TextArea chatArea;
    TextField msgflied;
    Button send;
    Label l1;
    Socket s;
    DataInputStream dis;
    DataOutputStream dos;

    client1(){

        setTitle("Chat");
        chatArea=new TextArea();
        msgflied= new TextField();
        send=new Button("Send");
        l1 =new Label("Connecting");
        GridLayout gd=new GridLayout(4,1);
        setSize(400,400);
        setLayout(gd);
        setVisible(true);

        add(chatArea);
        add(msgflied);
        add(send);
        send.addActionListener(this);

        try{
            s=new Socket("localhost",5000);
            dos=new DataOutputStream(s.getOutputStream());
            dis=new DataInputStream(s.getInputStream());

            l1.setText("Connected to Server");

            Thread t=new Thread(new Runnable() {
                @Override
                public void run() {
                    try{
                        while(true){

                            String s1=dis.readUTF();

                            if(s1==null){
                               break;
                            }
                            chatArea.append(s1);
                        }
                    }catch(Exception e){
                        System.out.println("Connection closed");
                    }
                }
            });
            t.start();

        } catch(Exception e){
            System.out.println("Connection closed");
        }

    }

    public void actionPerformed(ActionEvent ae) {
        try {
            String s1 = msgflied.getText();

            if (s1.length() == 0) {
                return;
            }
            dos.writeUTF(s1);
            msgflied.setText("");

            if (s1.equalsIgnoreCase("exit")) {
                s.close();
            }
        } catch (Exception e) {
            System.out.println("Connection closed");
        }
    }

     public static void main(String args[])
        {
            client1 c1=new client1();
        }

}
