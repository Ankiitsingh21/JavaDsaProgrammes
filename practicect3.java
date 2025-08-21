//import java.util.ArrayList;
//import java.util.Collections;
import java.util.*;

public class practicect3 {
  public static void main(String[] args) {
    String s = new String("Welcome to java");
     char a[]=new char[6];
    int start=3;
    int end=7;
    s.getChars(start, end, a, 0);
    System.out.println(a);
    System.out.println(a[2]);
    System.out.println(s.charAt(2));
   //comparison
   String e ="Welcome";
   String s3="Welcome";
   System.out.println(e.equalsIgnoreCase(s3));
   //comparison 2
   String c ="Hello";
   String s1="WELCOME";
   String s2="Byee";
   System.out.println(c.compareTo(s1));
   System.out.println(c.compareTo(s2));
   //pta nhi
    String org = "This is a test. This is, too.";
    String search = "is";
    String sub = "was";
    String result = "";
    int j;
    do { 
    System.out.println(org);
    j = org.indexOf(search);
    if(j != -1) 
    {
    result = org.substring(0, j);
    result = result + sub;
    result = result + org.substring(j + search.length());
    org = result;
    }
    } while(j != -1);
    //dont know
    ArrayList<Integer> ak = new ArrayList<Integer>();
    for (int i = 1; i <= 5; i++)
    ak.add(i);
    System.out.println(ak);
    ak.remove(3);
    System.out.println(ak);
    ak.set(0,7);
    Collections.sort(ak);
    for (int i = 0; i < ak.size(); i++)
    System.out.print(ak.get(i) + " ");
    System.out.println(ak.size());
    System.out.println(ak.get(2));
    //Ich weiß es nicht
     // Create an array list
    ArrayList al = new ArrayList();
    // add elements to the array list
    al.add("C");
    al.add("A");
    al.add("E");
    al.add("B");
    al.add("D");
    al.add("F");
    // Use iterator to display contents of al
    System.out.print("Original contents of al: ");
    Iterator itr = al.iterator();
    
    while(itr.hasNext()) {
    Object element = itr.next();
    System.out.print(element + " ");
    }
    System.out.println();
    
    // Modify objects being iterated
    ListIterator litr = al.listIterator();
    
    while(litr.hasNext()) {
    Object element = litr.next();
    litr.set(element + "+");
    }
    System.out.print("Modified contents of al: ");
    itr = al.iterator();
    
    while(itr.hasNext()) {
    Object element = itr.next();
    System.out.print(element + " ");
    }
    System.out.println();
    // Now, display the list backwards
    System.out.print("Modified list backwards: ");
    
    while(litr.hasPrevious()) {
    Object element = litr.previous();
    System.out.print(element + " ");
    }
    System.out.println();  
   
  }
          
}   
