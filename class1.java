class class1
{
   public static void main( String [] args)
   {
      //Student[] students = new Student[5];
      //Student Ankit;
      //Ankit = new Student();
      Student Ankit = new Student(07,82.6f,"Ankit singh");
      Student random = new Student();
      Student AA = new Student(random); 
      System.out.println(AA.name);
      Ankit.greeting();
      //Ankit.rno = 19;
      //Ankit.name = "Ankit Singh";
      //Ankit.marks= 82.6f;
      System.out.println(Ankit.rno);
      System.out.println(Ankit.name);
      System.out.println(Ankit.marks);
      //System.out.println(Arrays.toString(students));
   }
}
class Student
{
   int rno;
   float marks;
   String name;
   void greeting()
   {
      System.out.println("HI my Name is "+name);
   }
   //constructor
   Student()
   {
      System.out.println("Constructor");
   }
   //parameter constructor
   Student (int rno,float marks,String name) 
   {
      this.rno = rno;
      this.name = name;
      this.marks= marks;
   }
   //copy constructor
   Student(Student other)
   {
      this.rno = other.rno;
      this.name =other.name;
      this.marks=other.marks;
   }
}