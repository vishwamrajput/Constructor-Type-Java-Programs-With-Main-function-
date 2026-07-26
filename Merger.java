package Constructor.programwithmain;
import java.util.*;
public class Merger
{
    Scanner in = new Scanner(System.in);
    long n1,n2,mergNum;
    Merger()
    {
        n1=0;
        n2=0;
        mergNum=0;
    }
    void readNum()
    {
        System.out.println("Enter the first number");
        n1=in.nextInt();
        System.out.println("Enter the second number");
        n2=in.nextInt();
    }
    void JoinNum()
    {
        long k,o,u;int l=0;
        u=n2;
        while(u>0)
        {
            k=n2%10;
            l++;
            u=u/10;
        }
        o=(long)(n1*Math.pow(10,l));
        mergNum=mergNum+n2+o;
    }
    void show()
    {
        System.out.println("The original numbers are:");
        System.out.println(n1+" "+n2);
        System.out.println("The number after mergering");
        System.out.println(mergNum);
    }
    public static void main(String args[])
    {
        Merger ob =new Merger();
        ob.readNum();
        ob.JoinNum();
        ob.show();
    }
}