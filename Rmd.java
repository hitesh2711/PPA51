class Base
{
    public int A,B;
    public void fun()
    {
        System.out.println("inside base fun");
    }
    public void gun()
    {
        System.out.println("inside base gun");
    }
    public void sun()
    {
        System.out.println("inside base sun");
    }
    public void run()
    {
        System.out.println("inside base run");
    }

}
class Derived extends Base
{
    public int X,Y;
    public void fun()
    {
        System.out.println("inside derived fun");
    }
    public void sun()
    {
        System.out.println("inside derived sun");
    }

    public void mun()
    {
        System.out.println("inside derived mun");
    }
    public void bun()
    {
        System.out.println("inside derived bun");
    }


}

class Rmd
{
    public static void main(String A[])
    {
       Base bobj = new Derived();    //upcasting

       bobj.fun();        //derived fun
       bobj.gun();        //base gun
       bobj.sun();        //derived sun
       bobj.run();        //derived run
       //bobj.mun();        //error
       //bobj.bun();        //error

   

    }
}

//base bobj = new base()           no casting
//derived dobj = new derived()     no casting
//base bobj = new derived()        upcasting
