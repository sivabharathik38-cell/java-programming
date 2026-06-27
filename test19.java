import java.util.Scanner;
class test19{
    public static void main(String[] args) {
        Scanner siva =new Scanner(System.in);
        System.out.println("enter the num:");
        int num=siva.nextInt();
        for(int i=0;i<=10;i++){
            int sum=num*i;
            System.out.println(num+"X"+i+"="+sum);
        }
    }
}