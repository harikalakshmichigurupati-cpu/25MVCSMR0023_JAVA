
package week2;


class student{
    int roll_no = 81 ;
    int age = 19 ;

    void study(){
        System.out.println("Student is studying");
    }

    void display(){
        System.out.println("Student is" + age + "years old");
        System.out.println("Student roll no is :" + roll_no);
    }
}

public class obj_class {
    public static void main(String[] args) {


        student obj = new student() ;

        obj.display();
        obj.study();

    }
}


