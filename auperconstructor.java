class Person {
 Person()
 {
 System.out.println("Person class Constructor");
 }
}
class Student extends Person {
 Student()
 {
   // invoke or call parent class constructor
   System.out.println("Student");
   //super();
   //System.out.println("Student");
 }
}
public class auperconstructor
 {
    public static void main(String[] args) {
        Student s = new Student();
    }
}
