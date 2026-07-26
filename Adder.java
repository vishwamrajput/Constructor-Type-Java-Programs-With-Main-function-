package Constructor.programwithmain;
import java.util.*;
public class Adder
{
    Scanner in = new Scanner(System.in);
    int a[] = new int[2];
    Adder()
    {
        int i;
        for(i=0;i<2;i++)
        {
            a[i]=0;
        }
    }
    void readtime()
    {
        int i;
        System.out.println("Enter first hours and then minutes");
        for(i=0;i<2;i++)
        {
            a[i]=in.nextInt();
        }
    }
    void addtime( Adder X, Adder Y)
    {
        a[0]=X.a[0]+Y.a[0];
        a[1]=X.a[1]+Y.a[1];
        while(a[1]>=60)
        {
            a[0]++;
            a[1]=a[1]-60;
        }
    }
    void disptime()
    {
        System.out.println("Their sum is: "+a[0]+" hours "+a[1]+" minutes");
    }
    public static void main(String args[])
    {
        Adder ob1 = new Adder();
        Adder ob2 = new Adder();
        Adder ob3 = new Adder();
        ob1.readtime();
        ob2.readtime();
        ob3.addtime(ob1,ob2);
        ob3.disptime();
    }
}