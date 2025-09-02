package Multithreading;

public class MTMain {

    public static void main(String[] args) {

        OddEven oddEven = new OddEven();

        Thread t1 = new Thread(()->{
            oddEven.printOddEven(1);
        });

        Thread t2 = new Thread(()->{
            oddEven.printOddEven(0);
        });

//        t1.start();
//        t2.start();
    }
}
