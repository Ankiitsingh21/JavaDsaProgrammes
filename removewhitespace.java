public class removewhitespace {
    public static void main(String [] args)
    {
        String str1="Remove white spaces"; 
        String str=str1.replaceAll("\\s+","");
        System.out.println(str);
    }
}
