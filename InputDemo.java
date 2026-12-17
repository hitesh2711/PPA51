import java.util.*;
class InputDemo
{
    public static void main(String A[])
    {
        Scanner Sobj = new Scanner(System.in);
        
        int no1 = 0,no2 = 0,Ans = 0;
        System.out.println("enter first number:");
        no1 = Sobj.nextInt();
        System.out.println("enter second number:");
        no2 = Sobj.nextInt();

        Ans = no1 +no2;
        System.out.println("addition is :"+Ans);

    }

}