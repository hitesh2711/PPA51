#include<stdio.h>

#include<io.h>

int main()
{
    char FileName[20];
    int FD = 0;
    printf("enter the file name that you want to create:\n");
    scanf("%s",FileName);

    FD = creat(FileName,0777);
    if(FD == -1)
    {
        printf("unable to create the file \n");

    }
    else{
        printf("file is successfully created with FD :%d\n",FD);
    }


    return 0;
}