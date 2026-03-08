class MyThread extends Thread {
    private String threadName;
    MyThread(String name) {
        this.threadName = name;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(threadName + " - Count: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        }
        System.out.println(threadName + " has finished executing.");
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread th1 = new MyThread("Thread 1");
        MyThread th2 = new MyThread("Thread 2");

        th1.start();
        th2.start();
    }
}
