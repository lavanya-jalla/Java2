public class RecurPower {
    public static int Power(int x,int n){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }

        int P0wer1=Power(x, n-1);
        int Power=x*P0wer1;
        return Power;
    }
    public static void main(String[] args) {
        int ans=Power(2, 3);
        System.out.println(ans);
    }

    
}
