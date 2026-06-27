import java.util.Scanner;
class ex2{
    public static void main(String[]args){
        Scanner siva=new Scanner(System.in);
        int n=siva.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;
            
        }
        System.out.println("the sum is :");
        System.out.println(sum);

    }
}