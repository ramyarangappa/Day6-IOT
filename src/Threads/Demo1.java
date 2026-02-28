package Threads;
class MyThreads extends Thread{
    public void run(){
        System.out.println("Thread is running:");
    }
}
   public class Demo1{
    public static void main() {
        MyThread t1=new MyThread();
        t1.start();
    }
}
