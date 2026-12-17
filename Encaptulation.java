
class Arithmatic
{
    public int no1;     //characteristic
    public int no2;     //characteristic
    public Arithmatic()
    {
        System.out.println("inside default constructor");
        this.no1 = 0;
        this.no2 = 0;
    }
    public Arithmatic(int a,int b)
    {
        System.out.println("input parametrised constructor");
        this.no1 = a;
        this.no2 = b;

    }
    public int addition()
    {
        int ans = 0;
        ans = this.no1+this.no2;
        return ans;
    }
    public int subtraction()
    {
        int ans = 0;
        ans = this.no1-
        this.no2;
        return ans;
    }
}

class Encaptulation
{
    public static void main(String arg[])
    {
        System.out.println("inside main function");
        Arithmatic aobj1 = new Arithmatic();
        Arithmatic aobj2 = new Arithmatic(11,10);

         int ret = 0;
         ret = aobj2.addition();
         System.out.println("addition is:"+ret);

         ret = aobj2.subtraction();
         System.out.println("subtraction is:"+ret);

    }
}