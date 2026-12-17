#include<iostream>

using namespace std;
class demo
{
    public:
    int addition(int a, int b)  //defination(activa)  ,//addition@2ii
    {
        return a+b;
    }
    double addition(double a,double b) // overloaded defination(i10)   ,//ddition@2dd
    {
        return a+b;
    }
    int addition(int a,int b,int c) // overloaded defination (ertiga)  
    {
        return a+b+c;
    }


};

int main()
{
    demo obj;
    cout<<obj.addition(10,11)<<"\n";
    cout<<obj.addition(10.90,11.99)<<"\n";
    cout<<obj.addition(10,11,20)<<"\n";



    return 0;
}