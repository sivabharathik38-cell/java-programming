import java.util.Scanner;
class test10{
    public static void main(String[]args){
        Scanner siva=new Scanner(System.in);
        System.out.println("enter the salary:");
        int salary=siva.nextInt();
        System.out.println("enter the age:");
        int age=siva.nextInt();
        if(salary>=20000 || age<=25){
            System.out.println("enter the loan amount:");
            int loan=siva.nextInt();
            if(loan<=50000){
                System.out.println("you are eligible to loan");
            }
            else{
                System.out.println("maximum loan amount is 50000");
            }

        }
        else{
            System.out.println("you are not eligible");
        }
    }
}