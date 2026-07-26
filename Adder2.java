package Constructor.programwithmain;
import java.util.*;
public class Adder2
{
    Scanner in = new Scanner(System.in);
    int a[] = new int[4];
    Adder2()
    {
        int i;
        for(i=0;i<4;i++)
        {
            a[i]=0;
        }
    }
    void readtime()
    {
        int i;
        System.out.println("Enter first hours and then minutes and then seconds");
        for(i=0;i<4;i++)
        {
            a[i]=in.nextInt();
        }
    }
    void addtime( Adder2 X, Adder2 Y)
    {
        a[0]=X.a[0]+Y.a[0];
        a[1]=X.a[1]+Y.a[1];
        a[2]=X.a[2]+Y.a[2];
        a[3]=X.a[3]+Y.a[3];
        while(a[3]>=60)
        {
            a[2]++;
            a[3]=a[3]-60;
            while(a[2]>=60)
            {
                a[1]++;
                a[2]=a[2]-60;
                while(a[1]>=24)
                {
                    a[0]++;
                    a[1]=a[1]-24;
                }
            }
        }
    }
    void disptime()
    {
        System.out.println("Their sum is: "+a[0]+" days "+a[1]+" hours "+a[2]+" minutes "+a[3]+" seconds");
    }
    public static void main(String args[])
    {
        Adder2 ob1 = new Adder2();
        Adder2 ob2 = new Adder2();
        Adder2 ob3 = new Adder2();
        ob1.readtime();
        ob2.readtime();
        ob3.addtime(ob1,ob2);
        ob3.disptime();
    }
}