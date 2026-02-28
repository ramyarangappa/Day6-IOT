package Threads;

class MyThread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("MyThread" +i);
        }
    }
}
public class Example {
    static void main() {
        MyThread t1 = new MyThread();
        t1.start();

        for(int i=1;i<=5;i++){
            System.out.println("Main Thread:" +i);
        }
    }

}
