public class RecurFibo {
    public static void Fibo(int a,int b,int n){
        if(n==0){
            return;
        }
        System.out.println(a);
        Fibo(b, a+b, n-1);

    }

    public static void main(String[] args) {
        Fibo(0, 1, 7);
        
    }
    
}
