public class laptop{
    String name="";
    String proces="";
    int ram=0;
    int price=0;

    public static void main (String []args){
        laptop lap1=new laptop();
        lap1.name="siva";
        lap1.proces="intelj";
        lap1.ram=5;
        lap1.price=40000;
        laptop lap2=new laptop();
        lap2.name="deva";
        lap2.proces="intelj";
        lap2.ram=6;
        lap2.price=50000;
        System.out.println(lap2.price);

    }
}