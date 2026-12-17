  import java.lang.*;
 class Demo
{
   public Demo()
   {
    System.out.println("inside constructor");
   }
   protected void finalize()
   {
    System.err.println("inside finalize method");
   }

}
class ObjectDemo3
{
    public static void main(String A[])
    {
        Demo obj = new Demo();
        obj = null;
        System.gc();
          
    }
}