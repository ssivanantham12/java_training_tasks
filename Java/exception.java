public class exception{
    public static void main(String[] args){
    try {
    int a=10;
    int b=20;
    int c=a/b;
    System.out.println("result:"+c);    
    } catch (Exception e) {
        System.out.println("cannot divide by zero");
    }
    System.out.println("continuing code");
    }
}t