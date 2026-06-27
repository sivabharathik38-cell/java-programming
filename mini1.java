import java.util.Scanner;
class mini1{
    public static void main(String[]args){
        Scanner siva=new Scanner(System.in);
        System.out.println("Enter the num1:");
        double num1=siva.nextDouble();
        System.out.println("Enter the num2:");
        double num2=siva.nextDouble();
        System.out.println("Display menu");
        System.out.println("1.ADDITION");
        System.out.println("2.SUBTRACTION");
        System.out.println("3.MULTIPLICATION");
        System.out.println("4.DIVISION");
        System.out.println("Enter the choice:");
        int choice= siva.nextInt();
        double result;
        switch (choice) {
            case 1:
                result=num1+num2;
                System.out.println("the result is " + result);
                break;
            case 2:
                result=num1-num2;
                System.out.println("the result is " + result);
                break;
            case 3:
                result=num1*num2;
                System.out.println("the result is " + result);
                break;
            case 4:
                if(num2!=0){
                result=num1/num2;
                System.out.println("the result is " + result);
                
                }
                else{
                    System.out.println("divisible by zero");
                }
                break;
            case 5:
                System.out.println("invalid choice");
            
        }
            siva.close();
        
    }
}