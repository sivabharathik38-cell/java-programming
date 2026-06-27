import java.util.Scanner;
class mini2{
    public static void main(String[] args) {


        Scanner siva =new Scanner(System.in);
        double bill=0;
        System.out.println("enter the units");
        int units= siva.nextInt(); 
        if(units<=100){
            bill = units*1.5;
           
              
        }
        else if(units>=100 && units<=200){
             bill=((100*1.5)+((units-100)*2.5));
            
            
        }
        else if (units>=200 && units<=300){
             bill=((100*1.5)+(100*2.5)+((units-200)*4.0));
            
             
        }
        else {
             bill=((100*1.5)+(100*2.5)+(100*4.0)+((units-300)*5.0));
            
            
        }
        double amount=bill+50;
        System.out.println("the total amount:"+ amount);
        siva.close();

    }
}