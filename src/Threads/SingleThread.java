package Threads;

public class SingleThread {
    static void main() {
        System.out.println("Main Thread Started:");
        for(int i=0;i<5;i++){
            System.out.println("Main Thread:" +i);
        }
        System.out.println("Main Thread Started:");
    }
}
