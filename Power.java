
import java.util.Scanner;

public class Power {
    public static int Cal(int x,int n){
        int power=(int)Math.pow(x,n);
        return power;


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
         int n=sc.nextInt();
         int power=Cal(x, n);
         System.out.println("the power of a is: "+power);
    }

    
}
