//package Linkedlist;
class Node
{
    int data;
    Node next;
    Node(int data1)
    {
        this.data=data1;
        this.next=null;
    }
};
public class Linkedlist {
    private static Node convertarr2ll(int [] arr)
   {
    Node head = new Node(arr[0]);
    Node mover =head;
    for(int i=1;i<arr.length;i++)
    {
        Node temp = new Node(arr[i]);
        mover.next=temp;
        mover=temp;
        //mover=mover->next;
    }
    return head;
    }
    private static int lengthofll(Node head)
    {
    int count=0;
    Node temp=head;
    while(temp != null)
    {
        count++;
        temp=temp.next;
    }
    return count;
    }
    private static int searchinll(Node head,int search)
    {
        Node temp=head;
        while(temp != null)
        {
            if(temp.data==search)
            {
                return 1;
            }
            temp=temp.next;
        }
        return 0;
    }
    private static Node removehead(Node head)
   {
    if(head == null)
      {
        return head;
      }
      head=head.next;
      return head;
   }
    private static Node removetail(Node  head)
     {
         if(head == null || head.next == null)
            return null;
         Node temp=head;
          while(temp.next.next != null)
            temp=temp.next;
         temp.next=null;
         return head;
     }
     private static void print(Node head)
     {
         Node current = head;
         while(current != null)
         {
             System.out.print(current.data+" ");
            current=current.next;
         }
     }
     private static Node removeElementByindex(Node head,int k)
    {
    if(head == null)
    {
        return head;
    }
    if(k == 1)
    {
        head=head.next;
        return head;
    }
    int count=0;
    Node temp=head;
    Node prev=null;
    while(temp != null)
    {
        count++;
        if(count == k)
        {
            prev.next=prev.next.next;
            break;
        }
        prev=temp;
        temp=temp.next;
    }
    return head;
   }
   private static Node removeelement(Node head,int value)
   {
       if(head == null)
       {
           return head;
       }
       if(head.data==value)
       {
           head=head.next;
           return head;
       }
       Node temp=head;
       Node prev=null;
       while(temp != null)
       {
           if(temp.data == value)
           {
               prev.next=prev.next.next;
               break;
           }
           prev=temp;
           temp=temp.next;
       }
       return head;
   }
   private static Node insertathead(Node head,int data)
   {
       Node newnode = new Node(data);
       newnode.next=head;
       head=newnode;
       return head;
   }
   private static Node insertatlast(Node head,int data)
   {
     Node newnode=new Node(data);
      Node temp=head;
      while( temp.next != null)
      {
        temp=temp.next;
      }
      temp.next=newnode;
      return head;
   }
   private static Node insertatk(Node head,int pos,int element)  
   {
       if(head == null)
       {
           if(pos==1) return new Node(element);
           else return null;
       }
       else
       {
           if(pos==1)
           {
               Node temp=new Node(element);
               temp.next=head;
               head=temp;
               return head;
           }
           int count =0;
           Node temp=head;
           while(temp != null)
           {
               count ++;
               if(count == pos-1)
               {
                   Node newnode=new Node(element);
                   newnode.next=temp.next;
                   temp.next=newnode;
                   break;
               }
               temp=temp.next;
           }
       }
       return head;
    } 
    private static Node insertbeforevalue(Node head,int element,int value)  
    {
        if(head == null)
        {
            return null;
        }
        else
        {
            if(head.data==value)
            {
                Node temp=new Node(element);
                temp.next=head;
                head=temp;
                return head;
            }
            
            Node temp=head;
            while(temp.next != null)
            {
                
                if(temp.next.data == value)
                {
                    Node newnode=new Node(element);
                    newnode.next=temp.next;
                    temp.next=newnode;
                    break;
                }
                temp=temp.next;
            }
        }
        return head;
    }
    public static void main(String[] args) {
        int [] arr={2,5,6,8};
        Node y = new Node(arr[0]);
        System.out.println(y.data);
        Node head= convertarr2ll(arr);
        System.out.println(head.data);
        print(head);
        System.out.println("\n"+lengthofll(head));
        System.out.println(searchinll(head,5));
        head =removehead(head);
        print(head);
        head = removetail(head);
        System.out.print("\n");
        print(head);
        head=removeElementByindex(head, 2);
        System.out.println("");
        print(head);
        head=removeelement(head, 2);
        System.out.println("");
        print(head);
        head=insertathead(head, 23);
        System.out.println("");
        print(head);
        head=insertatlast(head, 53);
        System.out.println("");
        print(head);
        head=insertatk(head, 2,54);
        System.out.println("");
        print(head);
        head=insertbeforevalue(head, 2,54);
        System.out.println("");
        print(head);
    }
}
