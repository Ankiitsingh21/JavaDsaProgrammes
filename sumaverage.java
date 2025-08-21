public class sumaverage {
    public static void main(String [] args )
    {
       int arr[]={2,3,4,5,6,7,8};
       int c=0;
    for(int i=0;i<7;i++)
    {
       c+=arr[i];
    }
    int d=c/7;
    System.out.println("Sum : "+c);
    System.out.println("average : "+d);
    }
}
