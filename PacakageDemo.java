import Marvellous.Circle;
import Marvellous.Infosystem.Square;
class PackagesDemo
{
    public static void main(String Arg[])
    {
        Circle cobj = new Circle();
        float Ans = 0.0f;
        Ans = cobj.CircleArea(10.5f);
        System.out.println("area of circle is :"+Ans);
        
        Square sobj = new Square();
        Ans = sobj.SquareArea(10.5f);

        System.out.println("area of square is:"+Ans);

    }
}