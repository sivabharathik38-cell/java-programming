import java.util.Scanner;
class ex3{
    public static void main(String[]args){
        Scanner siva = new Scanner(System.in);
        System.out.println("enter the number:");
        int num=siva.nextInt();
        System.out.println(" the table are:");
        for(int i=1;i<=10;i++){
           System.out.println(num+"X"+i+"="+(num*i));

        }
        
        
    }
}