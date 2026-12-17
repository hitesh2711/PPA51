#include<stdio.h>

int main()
{
    int a =10,b = 10;
    int no1 = 0, no2 = 0;

    no1 = a--;   //post decrement(first initialize then decrement)
    printf("value of no1:%d\n",no1);
    printf("value of a:%d\n",a);

    no2 = --b;  //pre decrement(first decrement then initialize)
    printf("value of no2 :%d\n",no2);
    printf("value of b:%d\n",b);







    return 0;
}