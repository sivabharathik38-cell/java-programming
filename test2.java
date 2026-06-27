import java.util.Scanner;
class test2{
    public static void main (String[]args){
        Scanner siva =new Scanner(System.in);

        String name = siva.nextLine();
        double score= siva.nextDouble();
        siva.nextLine();
        String dept=siva.nextLine();
        System.out.println("entered score is " + score);
        double Score1=score/10;
        System.out.println("the score is " + Score1 +"/"+10);

    }
}