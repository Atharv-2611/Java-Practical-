class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName()
                    + " (Priority " + Thread.currentThread().getPriority() + "): step " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrupted.");
            }
        }
    }
}

class MyThread extends Thread {
    MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName()
                    + " (Priority " + getPriority() + "): step " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted.");
            }
        }
    }
}

public class Exp08_ThreadDemo {
    public static void main(String[] args) {
        MyRunnable runnableTask = new MyRunnable();
        Thread t1 = new Thread(runnableTask);
        t1.setName("Runnable-Thread");

        MyThread t2 = new MyThread("Extended-Thread");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        System.out.println(t1.getName() + " Priority: " + t1.getPriority());
        System.out.println(t2.getName() + " Priority: " + t2.getPriority());
        System.out.println("Before start - t1 alive: " + t1.isAlive() + ", t2 alive: " + t2.isAlive());

        t1.start();
        t2.start();

        System.out.println("After start - t1 alive: " + t1.isAlive() + ", t2 alive: " + t2.isAlive());

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted: " + e.getMessage());
        }

        System.out.println("After join - t1 alive: " + t1.isAlive() + ", t2 alive: " + t2.isAlive());
        System.out.println(Thread.currentThread().getName() + " thread completed.");
    }
}
