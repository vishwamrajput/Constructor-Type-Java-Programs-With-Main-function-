package Constructor.programwithmain;
import java.util.*;
class CheckPrime
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int n,i,k;
        System.out.println("Enter ''n' number of integers");
        n =in.nextInt();
        int a[] = new int[n];
        for(i=0;i<n;i++)
        {
            a[i]=in.nextInt();
        }
        System.out.println("The numbers whose sum of digits is prime are");
        for(i=0;i<n;i++)
        {
            k=check(a[i]);
            if(k==1)
            {
                System.out.print(a[i]+" ");
            }
        }
    }
    public static int check(int l)
    {
        int q,sum=0,p,i,m=0;
        q=l;
        while(q<=10)
        {
            q=l%10;
            sum=sum+q;
            q=l/10;
            if(q<10)
            {
                sum=sum+q;
                break;
            }
        }
        for(i=1;i<=sum;i++)
        {
            p=sum%i;
            if(p==0)
            {
                m=m+1;
            }
        }
        if(m==2)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}