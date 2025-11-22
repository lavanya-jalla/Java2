



// import java.util.Scanner;

// public class Functions {
//     public static void MyName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args) {
        
    
//     Scanner sc=new Scanner(System.in);
//     String name=sc.next();
//     MyName(name);
    
// }
// }
import java.util.Scanner;
public class Functions{
   
        public static int Cal(int a,int b){
            
            int sum=a+b;
            return sum;


        }
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
            int sum=Cal(a,b);
            System.out.println("sum of two numbers: "+sum);

        }
    
}