#include<stdio.h>

int main()
{
    int standard = 0;
    printf("enter your standard:\n");
    scanf("%d",&standard);

    switch (standard)
    {
    case  1:
        printf("your exam is at 8am\n");
            break;
    
    case  2:
        printf("your exam is at 9am\n");
            break;
            
    case  3:
        printf("your exam is at 10am\n");
            break;
            
    case  4:
        printf("your exam is at 11am\n");
            break;
    default:
    printf("you enter wrong choice\n");

        break;
    }


    return 0;
}