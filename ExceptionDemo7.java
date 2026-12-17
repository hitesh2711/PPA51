import java.io.*;
import java.util.Scanner;


class ExceptionDemo7
{
    public static void main(String[] args) 
{
    BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

    System.out.println("enter your age:");
    String name = bobj.readline();

    System.out.println("enter your age");
    int age =Integer.parseInt(bobj.readline());

    System.out.println("your name"+name);
    System.out.println("your age"+age);
        
}
}

    


