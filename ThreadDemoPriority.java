package org.example;
import java.util.*;
import java.io.*;

class myRunnable implements Runnable {
    @Override public void run() {
        for (int i = 0; i < 2; i++) {
            System.out.println("Child thread");
        }
    }
}
    class threadDemo{
        public static void main(String... args){
            myRunnable r=new myRunnable();
            Thread t=new Thread(r);
            t.setPriority(10);
            t.start();
            for (int i = 0; i < 3; i++) {
                System.out.println("Main thread ");
            }
        }
}

