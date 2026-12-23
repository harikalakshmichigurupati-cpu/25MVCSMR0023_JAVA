package week5;
class sherni {
    void eatingGame() {
        System.out.println("Sherni Won");
    }
}
class PuliBidda extends sherni {
    void eatingGame() {
        System.out.println("PuliBidda Won");
    }
}
class PuliChinnaBidda extends PuliBidda {
    void eatingGame() {
        System.out.println("PuliChinnaBidda Won");
    }
    void ludoGame() {
        System.out.println("PuliChinnaBidda won ludo");
    }
}

public class TigerFamily {
    public static void main(String[] args) {
        sherni obj=new PuliChinnaBidda();
        obj.eatingGame();
    }

}
