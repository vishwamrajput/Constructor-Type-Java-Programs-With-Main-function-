package Constructor.programwithmain;
import java.util.*;
public class TheString
{
    String str;
    int len,wordcount,cons;
    TheString()
    {
        str="";
        len=0;
        wordcount=0;
        cons=0;
    }
    TheString( String ds)
    {
        str=ds;
    }
    void countFreq()
    {
        int i,p,q=0;
        char ch;
        String str1[]=str.split(" ");
        wordcount=str1.length;
        for(String wrd : str1)
        {
            q=0;
            p=wrd.length();
            for(i=0;i<p;i++)
            {
                ch=wrd.charAt(i);
                if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'||ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                {
                    continue;
                }
                else
                {
                    cons++;
                }
            }
        }
    }
    void Display()
    {
        System.out.println("The Original Sentence is ");
        System.out.println(str);
        System.out.println("The Frequency of words "+wordcount);
        System.out.println("The Frequency of constant "+cons);
    }
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        String s;
        System.out.println("Enter the sentence");
        s=in.nextLine();
        TheString ob = new TheString(s);
        ob.countFreq();
        ob.Display();
    }
}