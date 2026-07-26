package Constructor.programwithmain;
import java.util.*;
public class MatrixOP
{
    int arr[][][]=new int[20][20][20];
    int m,n,k;
    MatrixOP()
    {
        int i,j,h;
        for(i=0;i<20;i++)
        {
            for(j=0;j<20;j++)
            {
                for(h=0;h<20;h++)
                {
                    arr[i][j][h]=0;
                }
            }
        }
    }
    void get()
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        m=in.nextInt();
        System.out.println("Enter the number of columns");
        n=in.nextInt();
        System.out.println("Enter the number of unknown area");
        k=in.nextInt();
        int i,j,h;
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                for(h=0;h<k;h++)
                {
                    arr[i][j][h]=(i*i)+(j*j)+(h*h);
                }
            }
        }
    }
    void show()
    {
        int i,j,h;
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                for(h=0;h<k;h++)
                {
                   System.out.print(arr[i][j][h]+" "); 
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    void cal()
    {
        int i,j,h,s1,s2,f;
        s1=0;s2=0;
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
                for(h=0;h<k;h++)
                {
                    if(i==j)
                    {
                        f=1;
                        for(k=2;k<arr[i][j][h];k++)
                        {
                            if(arr[i][j][h]%k==0)
                            {
                                f=0;
                            }
                            if(f==1)
                            {
                                s1=s1+arr[i][j][h];
                            }
                        }
                    } 
                }
            }
        }
        for(i=1;i<(m-1);i++)
        {
            for(j=1;j<(n-1);j++)
            {
                for(h=1;j<(k-1);h++)
                {
                    s2=s2+arr[i][j][h];
                }
            }
        }
        System.out.println("Sum of prime numbers on the left diagonal: "+s1);
        System.out.println("Sum of matrix elements execpt boundary elements: "+s2);
    }
    public static void main(String args[])
    {
        MatrixOP ob = new MatrixOP();
        ob.get();
        ob.show();
    }
}