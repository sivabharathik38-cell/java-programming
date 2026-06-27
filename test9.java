import java.util.Scanner;
class test9{
    public static void main(String[] args) {
        Scanner siva = new Scanner(System.in);
        String color = siva.nextLine();
        if(color.equals("red")){
            System.out.println("stop");
            
        }
        else if(color.equals("yellow")){
            System.out.println("get ready");

        }
        else if (color.equals("green")){
            System.out.println("go");
        }
        else{
            System.out.println("error");
        }
        }

    }
