public class reverseanarray {
    public static void main(String [] args)
    {
        int arr[]={1,2,3,4,5,6,7,8};
        int s=0;
        int e=7;
        while(s<=e)
        {
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            s++;
            e--;
        }
        for(int i=0;i<8;i++)
        {
            System.out.print(" "+arr[i]);
        }
    }
    
}
