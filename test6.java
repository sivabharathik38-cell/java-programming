import java.util.Scanner;
class test6{
    public static void main (String[]args){
        Scanner siva = new Scanner(System.in);
        int mark=siva.nextInt();
        if(mark>=35 && mark<=60){
            System.out.println("get video game");
        }
        else if(mark>=60 && mark<=90){
            System.out.println("get Iphone");
        }
        else if(mark>=90 && mark<=100){
            System.out.println("get macbook");
        }
        else{
            System.out.println("punishment");
        }


    }
}