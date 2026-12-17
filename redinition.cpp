#include<iostream>

using namespace std;

class base
{
    public:
    void fun()    //definition
    {
        cout<<"inside base fun\n";
    }

};
class derived : public base
{
    public:
    void fun()     //redifinition
    {
        cout<<"inside derived fun\n";
    }
};
int main()
{
  cout<<sizeof(base)<<"\n";
  base bobj;
  derived obj;
  
  


    return 0;
}