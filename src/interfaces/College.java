package interfaces;

public interface College {
    void staff();

    void student();
}

class Members implements College{
    public void staff(){
        System.out.println("Staffs taking class");
    }

    public void student(){
        System.out.println("Students are listening");
    }
}
class Main{
    public static void main(String[] args) {
        College c = new Members();
        c.staff();
        c.student();
    }
}