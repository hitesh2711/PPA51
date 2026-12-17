#include<iostream>

using namespace std;

class base 
{
    public:
    int a,b;
    //1000
    int addition(int no1,int no2)   //concreat method
    {
        return no1 + no2;
    }
    virtual int substraction(int no1,int no2) = 0;   //abstract method(beacuse no {}bracket)


};
class derived : public base
{
    public:
    int x,y;
    //2000
    int multiplication(int no1,int no2)     //concreat method
    {
        return no1 * no2;
    }
    //3000
    int substraction(int no1,int no2)       //concreat method
    {
        return no1 - no2;
    }

};
int main()
{

   derived dobj;

   

    return 0;
}