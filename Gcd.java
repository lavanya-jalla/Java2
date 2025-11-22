import java.util.Scanner;

public class Gcd {
    public static void main(String[] args) {
        int a,b,temp;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("enter two values");
        while(b>0){
            temp=b;
            b=a%b;
            a=temp;


        }
        System.out.println("Gcd of two numbers is:"+a);
    }
    
}
