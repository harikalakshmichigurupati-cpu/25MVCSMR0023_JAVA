package week4;

class Thirupathi {

    int asset() {
        return 5000000;
    }

}

class Harika extends Thirupathi{
    int asset() {
        return 1000000000;
    }
}

public class AssetEx {
    public static void main(String[] args) {

//        Thirupathi obj1 = new Thirupathi();
//        System.out.println(obj1.asset());

        Harika obj = new Harika();
        System.out.println(obj.asset());

    }
}
