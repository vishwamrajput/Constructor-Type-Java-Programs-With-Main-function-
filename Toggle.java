package Constructor.programwithmain;
import java.util.*;
public class Toggle
{
    Scanner in = new Scanner(System.in);
    String str,newstr;
    int len;
    Toggle()
    {
        str="";
        newstr="";
        len=0;
    }
    void readword()
    {
        System.out.println("Enter the word");
        str=in.next();
        len=str.length();
    }
    void toggle()
    {
        int i,k;
        char chr;
        for(i=0;i<len;i++)
        {
            k=0;
            chr=str.charAt(i);            
            k=(int)(chr);
            if(k>=65 && k<=90)
            {
                k=k+32;
            }
            else
            {
                k=k-32;
            }
            chr=(char)(k);
            newstr=newstr+chr;
        }
    }
    void display()
    {
        System.out.println("The word '"+str+"' becomes '"+newstr+"'");        
    }
    public static void main(String args[])
    {
        Toggle ob = new Toggle();
        ob.readword();
        ob.toggle();
        ob.display();
    }
}