class Demo
{
    public int no1;
    final public int no2 ;    //const int no2 = 21;in c++

    public Demo(int A,int B)
    {
        no1 = A;
        no2 = B;
    }
}
class FinalDemo3
{
    public static void main(String ARG[])
    {
        Demo dobj = new Demo(11,21);

        System.out.println("value of no1:"+dobj.no1);
        System.out.println("value of no2:"+dobj.no2);

        dobj.no1++;
        //dobj.no2++;    ->in cpp //dobj.no2 = dobj.no2+1;
    }
}