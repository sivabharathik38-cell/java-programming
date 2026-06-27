public class garden{
    int apple_price=20;
    int apple_count=5;
    void total_money(){
        int mul=apple_price*apple_count;
        System.out.println(mul);
    }
    public static void main(String[]args){
        garden siva= new garden();
        siva.total_money();
    }
}