import java.util.*;
public class add_ones {
    static Scanner ob=new Scanner(System.in);
    public static void main(String[] args) {
        int a;
        System.out.print("enter value for addition");
        a=ob.nextInt();
        sum(a);
    }
    static public void sum(int a)
    {
        int carry=0;
        StringBuilder result=new StringBuilder();
        while(a>0)
        {
            int b=a%10+carry+1;
            if(b>9)
            {
                result.append(0);
                carry=1;
            }
            else
            {
                result.append(b);
                carry=0;
            }
            a=a/10;
        }
        if(carry==1)
        {
            result.append(1);
        }
        System.out.print(result.reverse().toString());
    }
}
