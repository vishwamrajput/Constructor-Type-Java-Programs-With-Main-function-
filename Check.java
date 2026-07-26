package Constructor.programwithmain;
import java.util.*;
public class Check
{
    Scanner in = new Scanner(System.in);
    String word;
    int len;
    Check()
    {
        word="";
        len=0;
    }
    void acceptword()
    {
        System.out.println("Enter a word");
        word=in.next();
        word=word.toUpperCase();
    }
    boolean palindrome()
    {
        int i;
        String temp="",q=word;;
        char bit;
        len=word.length();
        for(i=0;i<len;i++)
        {
            bit=word.charAt(i);
            temp=bit+temp;
        }
        if(q==temp)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    void display()
    {
        if(palindrome())
            System.out.println("The given word "+word+" is palindrome");
        else
            System.out.println("The given word "+word+" is not palindrome");
    }
    public static void main(String args[])
    {
        Check ob = new Check();
        ob.acceptword();
        ob.display();
    }
}