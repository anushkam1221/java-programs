import java.util.*;
class AP
{
    public static void main (String args [])
    {
        int l,area,perimeter;
        System.out.println("enter l");
        Scanner obj = new Scanner(System.in);
        l=obj.nextInt();
        area = l*l ;
        perimeter = 4*l;
        System.out.println("area is = " + area);
        System.out.println("perimeter is  = " + perimeter);
    }
}