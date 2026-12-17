#include<iostream>
using namespace std;
template<class T>
class Array
{
    public:
    T *Arr;
    int size;

    Array(int no)
    {
        size = no;
        Arr = new T[size];
    }
    ~Array()
    {
        delete[]Arr;

    }
    void Accept()
    {
        cout<<"enter the elements\n";
        int iCnt = 0;
        for(iCnt = 0;iCnt<size;iCnt++)
        {
            cin>>Arr[iCnt];

        }
    }
       void Display()
       {
    
        cout<<" elements of the array are\n";
        int iCnt = 0;
        for(iCnt = 0;iCnt<size;iCnt++)
        {
            cin>>Arr[iCnt];

        }
    }   
};
int main()
{
    Array<int> aobj = (5);
    aobj.Accept();
    aobj.Display();
    
    Array<char> cobj = (5);
    cobj.Accept();
    cobj.Display();

    return 0;
}
//specific programming