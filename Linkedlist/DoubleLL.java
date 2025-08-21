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

public class DoubleLL {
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
    private static Node dlthead(Node head)
    {
        if(head == null)
        {
            return head;
        }
        if(head.next == null )
        {
            return null;
        }
        head=head.next;
        head.prev=null;
        return head;
    }
    private static Node dlttail(Node head)
    {
        if(head==null || head.next==null)
        {
            return null;
        }
        else
        {
        Node temp=head;
        while (temp.next != null) {
          temp = temp.next;
        }
        temp.prev.next = null;
        return head;
        }
    }
    private static Node dltkthelement(Node head,int k)
    {
       if(head == null)
        {
            return null;
        }
        int count =0;
        Node knode=head;
        while(knode!=null)
        {
            count++;
            if(count == k) break;
            knode=knode.next;
        }
        Node prev = knode.prev;
        Node front=knode.next;
        if(prev==null && front ==null)
        {
            return null;
        }
        if(prev == null)
        {
            return dlthead(head);
        }
        else if(front ==null)
        {
            return dlttail(head);
        }
        prev.next=front;
        front.prev=prev;
        knode.next=null;
        knode.prev=null;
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
    public static void main(String[] args) {
        int [] arr={2,5,6,8};
        Node head=convertarrtodll(arr);
        print(head);
        head=dlthead(head);
        print(head);
        head= dlttail(head);
        print(head);
        head= dltkthelement(head,2);
        print(head);
        
    }
}
