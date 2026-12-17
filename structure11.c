#include<stdio.h>
#pragma pack(1)
struct demo
{
    int i;
    float f;
    char ch;
    double d;
    /* data */
};

union hello
{
    int i;
    float f;
    char ch;
    double d;
    /* data */
};


int main()
{
    struct demo dobj;
    union hello hobj;
    printf("size of structure is:%d\n",sizeof(dobj));
    printf("size of structure is:%d\n",sizeof(hobj));


    return 0;
}