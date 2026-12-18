import java.util.Scanner;
class simpleinterest
{
    public static void main ( String args [])
    {
        double P,T,R, SI ;
        System.out.println("enter principal , time , rate of interest");
        Scanner obj = new Scanner ( System.in);
        P = obj.nextDouble();
        T = obj.nextDouble();
        R = obj.nextDouble();
        SI = (P*T*R)/100 ;
        System.out.println("Simple interest is = " + SI);
    }
}