
import java.util.Scanner;

public class Facto {
    public static void main(String[] args) {
        int n;
        int fact=1;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        
        if(n==0){
            System.out.println("The factorial is 1");
        }
        else if(n<0){
            
    
            System.out.println("enter a invalid number");
        }
        else{
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println("factorial of the number:"+fact);
    }
    
}}
