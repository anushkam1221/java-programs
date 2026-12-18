import java.util.*;
class perimeterofrectangle
{
    public static void main ( String args [])
    {
        int l,b,perimeter;
        System.out.println("enter l,b");
        Scanner obj = new Scanner (System.in);
        l=obj.nextInt();
        b=obj.nextInt();
        perimeter = 2*(l+b);
        System.out.println("perimeter of rectangle =" + perimeter );
        
    }
}