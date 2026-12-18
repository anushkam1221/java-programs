import java.util.*;
class Calculation
{
    public static void main (String args [])
    {
        int a,b, c;
        System.out.println("enter a,b");
        Scanner obj = new Scanner (System.in);
        a = obj.nextInt();
        b = obj.nextInt();
        System.out.println("Addition is =" +(a+b));
        System.out.println("Substraction is =" +(a-b));
        System.out.println("Multiplication is =" +(a*b));
        System.out.println("Divison is =" +(a/b));
        System.out.println("remainder is =" +(a%b));
    }
}