public class recursion {
    static int facatorial(int i)
    {
        if(i==1)
        {
            return 1;
        }
        else
        {
          return i*facatorial(i-1);
        }
    }
    public static void main(String[] args) {
        int number =5;
        int result = facatorial(number);
        System.out.println("Factorial of "+ number +" is : "+result );
    }
}
