class A
{
    private
     String name;
     int age;
     float marks;
     A()
     {
        System.out.println("Simple constructor has been called");
     }
     // parameter constructor;
     A(String name,int age,float marks)
     {
        this.name = name;
        this.age = age;
        this.marks = marks;
     }
     //copy constructor;
     A (A other)
     {
        this.name = other.name;
        this.age=other.age;
        this.marks=other.marks;
     }
     void output()
     {
        System.out.println("name : " +name);
        System.out.println("age : " +age);
        System.out.println("marks : " +marks);
     }
}
class Student
{
   int rollno;
   float marks;
   Student(float marks,int rollno)
   {
      this.marks =  marks;
      this.rollno = rollno;
   }
   int marks(Student obj)
   {
      System.out.println("marks : "+marks);
      return 0;
   }
}
public class class2 {
    public static void main(String [] args)
    {
      //default constructor;
      A on0 = new A();
      on0.output();
      //parameter constructor;
      A on1 = new A("Ankit singh",19,82.6f);
      A on2 = new A("Pranjal Rai",20,70.0f);
      //copy constructor;
      A on3 = new A(on1);
      on3.output();
      //on0.output();
      on1.output();
      on2.output();
    }
}
