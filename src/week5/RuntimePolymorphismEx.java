package week5;
class HarikaDad{
    void laddu() {
        System.out.println("HarikaDad Won");
    }
}
class Harika extends HarikaDad {
    void laddu() {
        System.out.println("Harika Won");
    }

    void jumka() {
        System.out.println("Lakme won");
    }
}
    public class RuntimePolymorphismEx {
        public static void main(String[] args) {
            HarikaDad obj1 = new HarikaDad();
            Harika obj2 = new Harika();
            HarikaDad obj = new Harika();
//            obj.laddu();
            obj2.jumka();

        }

    }

/*
HarikaDad obj=new Harika();
reference      actual object
 */