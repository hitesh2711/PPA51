import java.util.Scanner;

class ExceptionDemo1
{
    public static void main(String[] args) {
        int No1 = 0,No2 = 0,Ans = 0;
        Scanner sobj = new Scanner(System.in);
        System.out.println("enter ffirst no:");
        No1 = sobj.nextInt();

        System.out.println("enter sec no:");
        No2 = sobj.nextInt();
        Ans = No1 /No2;
        System.out.println("division is:"+Ans);
    }

}