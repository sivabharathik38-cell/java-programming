import java.util.Scanner;
class test11{
    public static void main(String []args){
        Scanner siva=new Scanner(System.in);
        System.out.println("Enter the num1:");
        int num1=siva.nextInt();
        System.out.println("Enter the num2:");
        int num2=siva.nextInt();
        String result=num1>num2?"num1 is greater":"num2 is greater";
        System.out.println(result);

    }
}