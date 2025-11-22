public class Recursion1 {
    public static void Print(int n){
    //     if(n==0){
    //         return;
    //     }
    //     System.out.println(n);
    //     Print(n-1);
    // }

    
    if(n==6){
        return;
    }
    System.out.println(n);
    Print(n+1);
}
    public static void main(String[] args) {
        // int n=6;
        int n=1;
        Print(n);
        
    }
    
}
