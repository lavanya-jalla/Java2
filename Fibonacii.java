
import java.util.Scanner;

public class Fibonacii {
    public static void main(String[] args) {
        
        
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=0;
        int j=1;
         System.out.println("fibonacii series");
        for(int count=1;count<=n;count++){
            System.out.print(i + " ");
            int next=i+j;
            i=j;
            j=next;
             
        }
      
       
        sc.close();
    }
    
}
