#include<stdio.h>

int main()
{
    int a = 10;  //4byte
    short int b = 10;  //2byte
    long int c = 10;   //8 byte

    printf("%d\n",sizeof(a));
    printf("%d\n",sizeof(b));
    printf("%d\n",sizeof(c));


    return 0;
}




