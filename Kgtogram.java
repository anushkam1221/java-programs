import java.util.*;
class Kgtogram
{
    public static void main ( String args [])
    {
        int a,gram;
        System.out.println("Enter weight in kg");
        Scanner obj = new Scanner (System.in);
        a = obj.nextInt();
        gram = a*1000;
        System.out.println( a + " kg  =  " +  gram  + " gram ");
    }
}