class MyThread extends Thread {
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " is in Runnable state.");
            Thread.sleep(2000);

            System.out.println(Thread.currentThread().getName() + " is still in Runnable state after sleep.");

            synchronized (this) {
                System.out.println(Thread.currentThread().getName() + " is waiting.");
                wait();
            }
            System.out.println(Thread.currentThread().getName() + " is back from waiting.");
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted.");
        }
        System.out.println(Thread.currentThread().getName() + " has finished executing.");
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        MyThread th1 = new MyThread();
        MyThread th2 = new MyThread();
        th1.start();
        Thread.sleep(1000);
        th2.start();
        th1.join();
        synchronized (th1) {
            th1.notify();
        }
        th2.join();
    }
}
