package org.example;
import java.util.*;
import java.io.*;

class Display{
    public synchronized void wish(String name){
        for(int i=1;i<=3;i++){
            System.out.println("Good Morning "+name);
        }
    }
}
class myThread extends Thread{
    Display d;
    String name;
    myThread(Display d, String name){
        this.d=d;
        this.name=name;
    }
    @Override public void run()
    {
        d.wish(name);
    }
}
public class Main{
    public static void main(String... args) throws InterruptedException
    {
        Display d=new Display();
        myThread t1=new myThread(d,"Dhoni");
        myThread t2=new myThread(d,"Yuvi");
        t1.start();
        t2.start();
    }
}
