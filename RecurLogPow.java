public class RecurLogPow {
    public static int Power(int x,int n){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }

       if(n%2==0){
        return Power(x, n/2)*Power(x, n/2);
       }
       else{
        return Power(x, n/2)*Power(x, n/2)*x;

       }
    }
    public static void main(String[] args) {
        int ans=Power(2, 3);
        System.out.println(ans);
    }
    
}
