import java.util.*;
class perimeteroftriangle
{
    public static void main ( String args [])
    {
        int a,b,c, perimeter;
        System.out.println("enter a,b,c");
        Scanner obj = new Scanner ( System.in);
        a=obj.nextInt();
        b=obj.nextInt();
        c=obj.nextInt();
        perimeter=a+b+c;
        System.out.println("perimeter of triangle = " + perimeter);

    }
}