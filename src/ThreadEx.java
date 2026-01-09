public class ThreadEx extends Thread{
    public void run(){
        System.out.println("Thread started");
    }

    public static void main(String[] args) {
        ThreadEx t = new ThreadEx();
        t.start();
    }
}
