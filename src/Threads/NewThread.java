package Threads;
 class MyTask implements Runnable {
     public void run() {
         for (int i = 1; i <= 5; i++) {
             System.out.println("MyThread:" + i);
         }
     }
 }

public class NewThread {
    static void main() throws Exception{
        MyTask obj=new MyTask();
        Thread t1 = new Thread(obj);
        t1.start();
        t1.join();
        for(int i=1;i<=5;i++){
            System.out.println("Main Thread:" +i);
        }
        System.out.println("Main Finished");
    }
}
