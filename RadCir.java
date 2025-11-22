
import java.util.Scanner;

public class RadCir {
    public static double Cal(int r){
        double pi=22.0/7;
        double Circumference=2 * pi * r;
        return Circumference;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        double Circumference=Cal(r);
        System.out.println(" "+Circumference);

    }
    
}
