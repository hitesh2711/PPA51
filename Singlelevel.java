class Base
{
    public int A,B;
    public Base()
    {
        System.out.println("inside Base constructor");
    }
    public void fun()
    {
        System.out.println("inside base fun");
    }
}
class Derived extends Base
{
    public int X,Y;
    public Derived ()
    {
        System.out.println("inside derived constructor");;
    }
    public void gun()
    {
        System.out.println("inside derived gun");
    }

}

class Singlelevel
{
    public static void main(String A[])
    {
        System.out.println("inside main method");
        Derived dobj = new Derived();
        dobj.fun();
        dobj.gun();

    }
}