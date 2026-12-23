package week3;

class Employee {
    int id;

     Employee() {
        this(10);
    }

     Employee(int id) {
        this.id = id;
    }

    void callAnotherMethod() {
        this.callingMethod();
    }

    void callingMethod() {
        System.out.println("Calling Method");
    }
    void act(Employee obj) {
        System.out.println(obj.id);
    }
    void callMethod() {
         act(this);
    }
}

public class ThisNotes {
    public static void main(String[] args) {
        Employee obj = new Employee(10);
        obj.callAnotherMethod();
    }
}
