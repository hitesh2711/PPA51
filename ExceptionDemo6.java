import java.nio.file.SecureDirectoryStream;
import java.util.Scanner;

class AgeInvalidException extends Exception{
    public AgeInvalidException(String str)
    {
        super(str);
        System.out.println("inside constructo");
    }
}
class ExceptionDemo6
{
    public static void main(String[] args) {
        int age = 0;

       Scanner sobj = new Scanner(System.in);
      System.out.println("enter your age");
      age = sobj.nextInt();
      try
    {
        System.out.println("inside try");
        if (age<18)
        {
            AgeInvalidException aobj = new AgeInvalidException("-----------------");
            throw aobj; 
             // throw new AgeInvalidException("youe age is less than 18");
        }
    }
            
        catch(AgeInvalidException obj)
        {
            System.out.println("inside catch");
            System.out.println(obj);
        }
        finally
        {
            System.out.println("inside finally");
        }
        System.out.println("end od application");
    }
    
}

