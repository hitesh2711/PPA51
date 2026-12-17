#include<iostream>

using namespace std;

class demo
{
    public:
    int i,j;   //non static (thali)
    static int k;  // static (thali ka bahar achar limbu elc jo plate ka bahar)
    demo()
    {
        i = 10;
        j = 20;
    }
    void fun()
    {
        cout<<"inside non static fun\n";
        cout<<this->i<<"\n";
        cout<<this->j<<"\n";
        cout<<k<<"\n";

    }
    static void gun()
    {
        cout<<"inside static gun\n";
        cout<<k<<"\n";
    }
};
int demo :: k = 30;      //k is ex of achar
int main()
{
   cout<<"value of k is ::"<<demo::k<<"\n";
   demo::gun();
   demo obj1;   //ex of thali1
   demo obj2;   //ex of thali2

   obj1.fun();
   obj2.fun();

   obj1.gun();
   obj2.gun();

   cout<<"value of k using object : "<<obj1.k<<"\n";
   cout<<"value of k using object : "<<obj2.k<<"\n";

    return 0;
}