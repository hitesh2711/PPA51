#include<stdio.h>
#include<stdlib.h>
#include<io.h>
#include<fcntl.h>
#include<unistd.h> 
int main()
{
    char FileName[20];
    int FD = 0;
    
    printf("enter the file name that you want to open:\n");
    scanf("%s",FileName);
      
    unlike(FileName);

    return 0;
}
