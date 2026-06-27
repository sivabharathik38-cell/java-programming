import java.util.Scanner;
class test7{
    public static void main(String[] args) {
        Scanner siva = new Scanner(System.in);
        int Score= siva.nextInt();
        if(Score<=50){
            System.out.println("you need to improve");
        }
        else if(Score>=50 && Score<=70){
            System.out.println("good job");
        }
        else if(Score>70 && Score<=100){
            System.out.println("excellent performance");
        }

    }
}