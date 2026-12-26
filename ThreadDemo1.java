package org.example;
import java.util.*;
import java.io.*;

class myThread extends Thread {
    @Override public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Child thread");
        }
    }
}
    class threadDemo{
        public static void main() {
            myThread t = new myThread();
            t.start();
            for (int i = 0; i < 3; i++) {
                System.out.println("Main thread ");
            }
        }
        }

