class test15{
    public static void main(String[] args) {
        System.out.println("the numbers divisible by 3 and 5 are:");
        for(int i=1;i<=100;i=i+1){
            if((i%3==0)&&(i%5==0)){
                System.out.println(i);
            }
        }
    }
}