import java.util.Scanner;
class test8{
    public static void main (String[]args){
        Scanner siva =new Scanner(System.in);
        int tamil=siva.nextInt();
        int english=siva.nextInt();
        int maths=siva.nextInt();
        int science=siva.nextInt();
        int social=siva.nextInt();
        int total = tamil+english+maths+science+social;
        int average=total/5;
        if(average<=35){
            System.out.println("additional class is required");
        }
        else{
            System.out.println("you are good to go");
        }
        

    }
    
}