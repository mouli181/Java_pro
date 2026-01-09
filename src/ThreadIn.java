public class ThreadIn implements Runnable{
    public void run(){
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        ThreadIn t = new ThreadIn();
        Thread my = new Thread(t);
        my.start();
    }
}
