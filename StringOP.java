package Constructor.programwithmain;
import java.util.*;
public class StringOP
{
    String str, rev;
    StringOP()
    {
        str="";
        rev="";
    }
    void input()
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a sentence");
        str=in.nextLine();
    }
    void process()
    {
        char b;
        int i,p;
        p=str.length();
        for(i=0;i<p;i++)
        {
            b=str.charAt(i);
            rev=b+rev;
        }
        System.out.println("The reverse sentence: "+rev);
    }
    void find()
    {
        int w;
        StringTokenizer st =new  StringTokenizer(str);
        w=st.countTokens();
        System.out.println("Number of words in sentence: "+w);
        System.out.println("Number of spaces in sentence: "+(w-1));
    }
    public static void main(String args[])
    {
        StringOP ob = new StringOP();
        ob.input();
        ob.process();
        ob.find();
    }
}