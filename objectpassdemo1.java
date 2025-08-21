public class objectpassdemo1 {
        public static void main(String args[])
        {
        // Creating object of above class inside main()
        ObjectPassDemo ob1 = new ObjectPassDemo(100, 22);
        ObjectPassDemo ob2 = new ObjectPassDemo(100, 22);
        ObjectPassDemo ob3 = new ObjectPassDemo(-1, -1);
        System.out.println("ob1 == ob2: "+ ob1.equalTo(ob2));
        System.out.println("ob1 == ob3: "+ ob1.equalTo(ob3));
        }
}
class ObjectPassDemo {
        int a, b;
        // Constructor
        ObjectPassDemo(int i, int j)
        {
        a = i;
        b = j;
        }
        // Method
        boolean equalTo(ObjectPassDemo o)
        {
          System.out.println(a+" "+o.a+" "+b+" "+o.b);
         return (o.a == a && o.b == b);
        }
       }
