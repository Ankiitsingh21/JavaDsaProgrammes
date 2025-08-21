import java.util.Stack;
class Node
{
    
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data=data;
        this.next=null;
        this.prev=null;
    }
    Node(int data,Node prev,Node next)
    {
        this.data=data;
        this.next=next;
        this.prev=prev;
    }
};
public class reverseDll{
    private static Node convertarrtodll(int [] arr)
    {
        Node head =new Node(arr[0]);
        Node prev=head;
        for(int i=1;i<arr.length;i++)
        {
           Node temp=new Node(arr[i]);
           temp.prev=prev;
           prev.next=temp; 
           prev=temp;
        }
        return head;
    }
    private static void print(Node head)
    {
        Node temp=head;
        System.out.println("");
         while(temp != null)
         {
             System.out.print(temp.data+" ");
             temp=temp.next;
         }
    }
    private static Node reverseDLL(Node head)
    {   
        Stack<Integer> st = new Stack<>();
        Node temp=head;
        while(temp !=null)