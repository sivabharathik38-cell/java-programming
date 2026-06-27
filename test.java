import java.util.Scanner;
class test{
    public static void main (String[]args){
        Scanner siva = new Scanner(System.in);
        String name = siva.nextLine();
        int age=siva.nextInt();
        siva.nextLine();
        String address=siva.nextLine();
        System.out.println("the name is " +  name);
        System.out.println("the age is "  +  age);
        System.out.println("the address is "  +  address);
            }
}