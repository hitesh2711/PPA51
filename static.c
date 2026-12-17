#include<stdio.h>
void Display()
{
   int i = 10;
   static int j = 10;

   i++;
   j++;
   printf("value if i :%d\n",i);
   printf("value if j :%d\n",j);

}
int main()
{
    Display();
    Display();
    Display();
    Display();




    return 0;
}