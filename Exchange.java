package Constructor.programwithmain;
import java.util.*;
public class Exchange
{
    Scanner in = new Scanner(System.in);
    String sent,rev;
    int size;
    Exchange()
    {
        sent="";
        rev="";
        size=0;
    }
    void readsentence()
    {
        System.out.println("Enter the sentence");
        sent=in.nextLine();
    }
    void exfirstlast()
    {
        int s;
        char chf,chl;
        String temp;
        String word[] = sent.split(" ");
        for(String wrd : word)
        {
            s=wrd.length();
            chf=wrd.charAt(0);
            chl=wrd.charAt(s-1);
            if(s>1)
            {
                temp=chl+wrd.substring(1,s-1)+chf;
                rev=rev+' '+temp;
            }
            else
            {
                rev=rev+' '+wrd;
            }
        }
    }
    void display()
    {
        System.out.println("The Original sentence is ");
        System.out.println(sent);
        System.out.println("The Reversed sentence is ");
        System.out.println(rev);
    }
    public static void main(String args[])
    {
        Exchange ob = new Exchange();
        ob.readsentence();
        ob.exfirstlast();
        ob.display();
    }
}