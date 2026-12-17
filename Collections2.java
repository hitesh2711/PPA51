import java.util.*;

class Collections2
{
    public static void main(String A[])
    {
        Stack<String> sobj = new Stack<String>();

        sobj.push("c programming");
        sobj.push("c++ programming");
        sobj.push("java programming");
        sobj.push("python programming");

       System.out.println(sobj);

       String ret = sobj.pop();

       System.out.println(ret);

    } 
}