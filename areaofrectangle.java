import java.util.*;
class areaofrectangle
{
    public static void main (String args [])
    {
        int l,b,area;
        System.out.println("enter l,b");
        Scanner obj = new Scanner (System.in);
        l=obj.nextInt();
        b=obj.nextInt();
        area = l*b;
        System.out.println(area);
    }
}