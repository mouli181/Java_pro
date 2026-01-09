public class ThredEc extends Thread {
    public void run(){
        System.out.println("Thread is started");
    }

    public static void main(String[] args) {
        ThredEc t = new ThredEc();
        t.start();
    }
}
