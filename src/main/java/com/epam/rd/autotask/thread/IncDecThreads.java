package com.epam.rd.autotask.thread;

public class IncDecThreads {
    static final int COUNT = 5000;
    static long value;

    static class Increment extends Thread{
        @Override
        public void run() {
            for (int i=1; i <= COUNT; i++)
                System.out.println("Increment" + " : "+this.getName()+" : " + value);
        }
    }

    static class Decrement implements Runnable{
        @Override
        public void run() {
            for (int i=1; i <= COUNT; i++)
                System.out.println("Decrement " + " : "+Thread.currentThread().getName()+" : " + value);
        }
    }

    public static void main(String[] args) {
        Increment increment = new Increment();
        Thread decrement = new Thread(new Decrement());
        increment.start();
        decrement.start();
    }
}



