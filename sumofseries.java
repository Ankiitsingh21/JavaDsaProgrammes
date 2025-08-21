public class sumofseries {
    public static void main(String [] args)
    {
        int sum=0;
        for (int i=1;i<=100;i++)
        {
            sum+=i;
        }
        System.out.println(sum);
        int sum1=1;
        for (int i=1;i<=100;i++)
        {
            sum1+=(i*i);
        }
        System.out.println(sum1);
    }
}
