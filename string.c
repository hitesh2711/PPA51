#include<stdio.h>
#include<string.h>
int main()
{
    char arr[] = {'h','e','l','l','o','\0'};
    char brr[]= "hello";

    printf("%d\n",sizeof(arr));
    printf("%d\n",sizeof(brr));

    printf("length of string is:%d\n",strlen(arr));
        printf("length of string is:%d\n",strlen(brr));


    return 0;
}