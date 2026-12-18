import java.util.*;
class Addition4
{
    public static void main (String args [])
    {
        int a,b, c;
        System.out.println("enter a");
        Scanner obj = new Scanner (System.in);
        a = obj.nextInt();

        System.out.println("enter b");
        Scanner obj1 = new Scanner (System.in);
        b = obj1.nextInt();
        
        c = a+b ;
        System.out.println("ans is =" +(a+b));
    }
}