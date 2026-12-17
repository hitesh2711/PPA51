#include<iostream>
using namespace std;
class Array
{
    public:
    int *Arr;
    int size;

    Array(int no)
    {
        size = no;
        Arr = new int[size];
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
    Array aobj = (5);
    aobj.Accept();
    aobj.Display();

    return 0;
}
//specific programming