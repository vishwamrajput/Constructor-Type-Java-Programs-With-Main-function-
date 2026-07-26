package Constructor.programwithmain;
import java.util.*;
public class Rupee
{
    Scanner in = new Scanner(System.in);
    int a[] = new int[2];
    Rupee()
    {
        int i;
        for(i=0;i<2;i++)
        {
            a[i]=0;
        }
    }
    void readrupee()
    {
        int i;
        System.out.println("Enter first rupees and then paise");
        for(i=0;i<2;i++)
        {
            a[i]=in.nextInt();
        }
    }
    void addrupee( Rupee X, Rupee Y)
    {
        a[0]=X.a[0]+Y.a[0];
        a[1]=X.a[1]+Y.a[1];
        while(a[1]>=100)
        {
            a[0]++;
            a[1]=a[1]-100;
        }
    }
    void disprupee()
    {
        System.out.println("Their sum is: "+a[0]+" rupees "+a[1]+" paise");
    }
    public static void main(String args[])
    {
        Rupee ob1 = new Rupee();
        Rupee ob2 = new Rupee();
        Rupee ob3 = new Rupee();
        ob1.readrupee();
        ob2.readrupee();
        ob3.addrupee(ob1,ob2);
        ob3.disprupee();
    }
}