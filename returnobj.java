class objectreturndeno
{
    int a=0;
    objectreturndeno(int i)
    {
        a=i;
    }
    objectreturndeno incrbytem()
    {
      objectreturndeno temp = new objectreturndeno(a+10);
      return temp;
    }
}

public class returnobj {
    public static void main(String[] args) {
        objectreturndeno ob1 = new objectreturndeno(10);
        objectreturndeno ob2;
        ob2=ob1.incrbytem();
        System.out.println(" first vale : "+ ob1.a+" after value : "+ ob2.a);
    }
    
}
