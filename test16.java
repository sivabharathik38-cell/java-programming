import java.util.Scanner;
class test16{
    public static void main(String[]args){
        Scanner siva=new Scanner(System.in);
        int[] array=new int[5];
        array[0]=siva.nextInt();
        array[1]=siva.nextInt();
        array[2]=siva.nextInt();
        array[3]=siva.nextInt();
        array[4]=siva.nextInt();
        int sum=array[0]+array[1]+array[2]+array[3]+array[4];
        System.out.println(sum);


    }
}