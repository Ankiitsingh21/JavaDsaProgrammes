public class reversestring {
    public static void main(String [] args)
    {
      String[] arr={"a","n","k","i","t"};
      String a="";
       for(int i=arr.length-1;i>=0;i--)
       {
        a+=arr[i];
       }
       System.out.println(a);
    }
}
