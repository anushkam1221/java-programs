import java.util.*;
class Addition2
{
    public static void main (String args [])
    {
        int a,b, c;
        System.out.println("enter a,b");
        Scanner obj = new Scanner (System.in);
        a = obj.nextInt();
        b = obj.nextInt();
        c = a+b ;
        System.out.println("ans is =" + (a+b));
    }
}
