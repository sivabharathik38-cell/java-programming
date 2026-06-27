import java.util.Scanner;
public class school{
    String passorfail(int result)
    {
        if(result>=30){
            return"pass";
        }
        else{
            return "fail";
        }

    }
    public static void main(String[]args){
        Scanner deva =new Scanner(System.in);
        System.out.println("enter the marks");
        int result=deva.nextInt();
        school siva=new school();
        String res=siva.passorfail(result);
        System.out.println(res);
    }
}