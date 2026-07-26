package Constructor.programwithmain; 
import java.util.*;
class Mixer
{
    int arr[];
    int n;
    Scanner in = new Scanner(System.in);
    Mixer(int nn)
    {
        n=nn;
        arr=new int[n];
    }
    void accept()
    {
        System.out.println("Enter elements of both array one by one in ascending order");
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
        }
    }
    Mixer mix(Mixer A)
    {
        Mixer t = new Mixer(n+A.n);
        for(int i =0;i<A.n;i++)
        {
            t.arr[i] = A.arr[i];
        }
        for(int j =0;j<n;j++)
        {
            t.arr[A.n+j] = arr[j];
        }
        return(t);
    }
    void display()
    {
        System.out.println("Merged elements");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    public static void main(String args[])
    {
        Mixer ob1 = new Mixer(6);
        Mixer ob2 = new Mixer(7);
        Mixer ob3 = new Mixer(13);
        ob1.accept();
        ob2.accept();
        ob3=ob2.mix(ob1);
        ob3.display();
    }
}