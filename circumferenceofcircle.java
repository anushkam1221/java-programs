import java.util.*;
class circumferenceofcircle
{
    public static void main ( String args [])
    {
        double r,circum ;
        System.out.println("enter r");
        Scanner obj = new Scanner(System.in);
        r = obj.nextDouble();
        circum = 2*3.142*r ;
        System.out.println("circumference of circle =" + circum);

    }
}