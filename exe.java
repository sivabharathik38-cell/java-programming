public class exe{

    void sum(int a,int b)
    {
        System.out.println(a+b);
    }
    void sub(int a,int b)
    {
        System.out.println(a-b);
    }
    void mul(int a,int b)
    {
        System.out.println(a*b);
    }
    void div(int a,int b)
    {
        System.out.println(a/b);
    }
    public static void main(String[]args){
        exe siva=new exe();
        siva.sum(20,30);
        siva.sub(30,20);
        siva.mul(20,30);
        siva.div(60,30);
    }
}