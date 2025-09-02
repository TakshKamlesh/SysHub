package Multithreading;

public class OddEven {

    int N = 15, n = 1;
    public synchronized void printOddEven(int threadId){
        while(n <= N){
            while (threadId!=n%2){
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            if(n <= N){
                System.out.println(threadId + " " + n);
                n++;
                notify();               }
        }
    }
}
