public class grow{
    void chocolate(int money){
        System.out.println(money);
        System.out.println("chocolate purchased");
    }
    void brush(int money){
        System.out.println(money);
        System.out.println("brush purchased");
    }
    public static void main(String[]args){
        grow siva=new grow();
        siva.chocolate(30);
        siva.brush(10);
    }
}