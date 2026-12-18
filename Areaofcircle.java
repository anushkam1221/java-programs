import java.util.*;
class areaofcircle
{
    public static void main(String args [])
    {
        double r,area;
        System.out.println("enter r");
        Scanner obj = new Scanner (System.in);
        r = obj.nextDouble();
        area = 3.142*r*r ;
        System.out.println("area of circle = " + area);

    }
}