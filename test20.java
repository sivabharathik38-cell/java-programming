import java.util.Scanner;
class test20{
    public static void main(String[] args) {
        Scanner siva =new Scanner(System.in);
        System.out.println("enter arr:");
        int arr=siva.nextInt();
        int[]array=new int[arr];
         System.out.println("enter arr elements:");
        for(int i=0;i<arr;i++){
            array[i]=siva.nextInt();
        }
        int mid=arr/2;
         System.out.println("mid elements:");
        System.out.println(array[mid]);

    }
}