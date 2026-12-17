#include<stdio.h>

struct demo
{
    int no;
    float f;
    /* data */
};

int main()
{
    struct demo arr[3];
    arr[0].no = 11;
    arr[0].f = 10.1;

    arr[1].no = 21;
    arr[1].no = 20.1;

    arr[2].no = 51;
    arr[2].no = 30.1;




    return 0;
}