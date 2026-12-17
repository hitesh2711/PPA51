#include<iostream>

using namespace std;

class demo
{
    public:
    int no1 ,no2,no3;
    //parameterized construction with default argument
    demo(int a =11,int b= 21,int c= 51)
    {
        no1 = a;
        no2 = b;
        no3 = c;
    }

};
int main()
{
   demo obj1();
   demo obj2(10);
   demo obj3(10,20);
   demo obj4(10,20,30);

    return 0;
}