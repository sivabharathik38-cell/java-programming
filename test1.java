import java.util.Scanner;
class test1{
    public static void main(String[]args){
        Scanner siva = new Scanner(System.in);
        int a=siva.nextInt();
        int b=siva.nextInt();
        int c=siva.nextInt();
        int d=a*b*c;
        System.out.println("the value of d is" + d);
        int e=a+b+c;
         System.out.println("the value of e is" + e);
        int f=d/e;
         System.out.println("the value of f is" + f);
    }
}