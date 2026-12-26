import java.util.*;
public class check_string {
    static Scanner ob=new Scanner(System.in);
    public static void main(String[] args)
    {
        String a="iabcdef";
        String b="abc";
        checkString(a, b);
    }
    public static void checkString(String a, String b)
    {
        HashSet <String> hm=new HashSet<>();
        for(int i=0;i<a.length()-b.length();i++)
        {
            hm.add(a.substring(i, i+b.length()));
        }
        if(hm.contains(b))
        {
            if(b.charAt(0)=='a' || b.charAt(0)=='e' || b.charAt(0)=='i' || b.charAt(0)=='o' || b.charAt(0)=='a')
            {
                System.out.print("correct");
            }
            else
            {
                System.out.print("present but not vowel");
            }
        }
        else
        {
            System.out.print("not present");
        }
    }
}
