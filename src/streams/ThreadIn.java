package streams;

public class ThreadIn implements Runnable{
    public void run(){
        System.out.println("Thread is started");
    }

    public static void main(String[] args) {
        ThreadIn t = new ThreadIn();
        Thread t1 = new Thread(t);
        t1.start();
    }
}
