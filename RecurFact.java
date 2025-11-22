public class RecurFact {
    public static int CalFac(int n){
        if(n==0 ||n==1){
            return 1;
        }


        int Fact_num1=CalFac(n-1);
        int Fact_num=n*Fact_num1;
        return Fact_num;
    }
    public static void main(String[] args) {
        int n=4;
        int fac=CalFac(n);
        System.out.println(fac);
        
    }
    
}
