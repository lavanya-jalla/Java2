import java.util.Scanner;

public class Infinite {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num;
        do{
            System.out.println("enter a number");
            num=sc.nextInt();
        }while(num!=0);{
            System.out.println("loop ended");
        }
    }
    
}
