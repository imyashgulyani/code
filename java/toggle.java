import java.util.*;
public class toggle {
    public static void main(String[] args)
    {
        String s="weLLcoMe";
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            int a=c;
            if(a>=65 && a<=90)
            {
                a+=32;
            }
            else if(a>=97 && a<=122)
            {
                a-=32;
            }
            s=s.substring(0,i)+(char)a+s.substring(i+1);
        }
        System.out.println(s);
    }
}
