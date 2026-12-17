#include<stdio.h>
#include<stdlib.h>
int Value = 11;                         //exter
int Date;                               //exter
void Demo()
{
    int i = 10;                         //auto
    static int j = 20;                  //static
    register int k = 30;                //register
}
int main()
{
   int *p = NULL;

   p=(int *)malloc(5 * sizeof(int));    //Dynamic memory

   DEmo();


    return 0;
}