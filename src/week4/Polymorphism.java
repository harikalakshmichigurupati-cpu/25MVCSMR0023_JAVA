package week4;

class Math {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Math obj = new Math();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
    }
}
 /*
 POLYMORPHISM
 it is of 2 types
  ------------------------------------------------
 - compiletime polymorphism (method overloading)
 same class
 method name sould be same
 return type should be same
 no of parameters should be different
  ------------------------------------------------
 - runtime polymorphism (method overriding)
multiple classes
method name should be same
return type should be same
no of parameters should be same
  */
