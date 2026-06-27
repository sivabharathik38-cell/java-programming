import java.util.Scanner;
class test13{
    public static void main(String[] args) {
        Scanner siva=new Scanner(System.in);
        System.out.println("Enter the value a:");
        int a=siva.nextInt();
        System.out.println("Enter the value b:");
        int b=siva.nextInt();
        System.out.println(" the values are:");
        for(int i=a;i<=b;i=i+1){

            System.out.println(i);
        }
    }
}