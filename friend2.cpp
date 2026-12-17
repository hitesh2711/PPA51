#include<iostream>

using namespace std;

class hello
{
    public:
    void fun();
};


class demo
{
    public:
    int i;
    private:
    int j;
    protected:
    int k;
    public:
    demo()
    {
        i = 10;
        j = 20;
        k = 30;
    }
    friend void hello::fun();


};
int main()
{
    hello hobj;
    hobj.fun();


    return 0;
}