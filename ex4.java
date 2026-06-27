import java.util.Scanner;
class ex4{
    public static void main(String[]args){
        Scanner siva=new Scanner(System.in);
        System.out.println(" enter n:");
        int n=siva.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
           
        }
         System.out.println(fact);

    }
}