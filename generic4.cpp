#include<iostream>
using namespace std;
template<class T>
 T Addition(T No1,T No2)
{
    int Ans;
    Ans = No1+No2;
    return Ans;
}
int main()
{
    int A = 10,b = 11;
    cout<<Addition(A,b)<<"\n";

    float x = 10.0f,y = 11.1f;
    cout<<Addition(x,y)<<"\n";
    
    double p = 90.99,q = 78.55;
    cout<<Addition(p,q)<<"\n";


    return 0;
}
//generic programming