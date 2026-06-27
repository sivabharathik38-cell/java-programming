import java.util.Scanner;
public class find{
    void evenorodd(int num){
        if(num%2==0){
            System.out.println(num+" is even num");
        }
        else{
            System.out.println(num+" is odd num");
        }
    }
    public static void main(String[]args){
        Scanner deva=new Scanner(System.in);
        find siva= new find();
        System.out.println("enter the num :");
        int fin=deva.nextInt();
        siva.evenorodd(fin);
    }
}