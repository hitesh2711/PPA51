import java.util.Scanner;

class ExceptionDemo3
{
    public static void main(String[] args) {
        int No1 = 0,No2 = 0,Ans = 0;
        Scanner sobj = new Scanner(System.in);
        System.out.println("enter ffirst no:");
        No1 = sobj.nextInt();

        System.out.println("enter sec no:");
        No2 = sobj.nextInt();
        try{
            System.out.println("inside try block");
            Ans = No1 /No2;
        }
        catch(ArithmeticException obj)
        {
            System.out.println("inside catch block");
            System.out.println(obj);
        }
        System.out.println("division is:"+Ans);
    }

}