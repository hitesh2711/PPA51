#include<stdio.h>
#include<stdlib.h>
#include<io.h>
#include<fcntl.h>
#include<unistd.h> 
int main()
{
    char FileName[20];
    int FD = 0;
    char Data[100] = {'\0'};

    printf("enter the file name that you want to open:\n");
    scanf("%s",FileName);

    FD = open(FileName , O_RDWR);
    if(FD == -1)
    {
        printf("unable to open the file \n");
        return -1;

    }
    else
    {
        printf("file is successfully opened with FD :%d\n",FD);
    }
    read(FD,Data,10);
    printf("Data fr file is:%s\n",Data);
    close(FD);

    return 0;
}
