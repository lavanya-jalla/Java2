
import java.util.Scanner;

// Write a function to print the sum of all odd numbers from 1 to n.

public class OddSum {
    public void Cal(){
        int n,Esum=0,Osum=0;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        
            for(int i=0;i<=n;i++){
                if(i%2!=0){
                    Esum+=i;
                }
                
                    if(i%2==0){
                        Osum+=i;
                    }
                
                }
                System.out.println("the odd sum is"+Esum);
                System.out.println("the odd even is"+Osum);

           
       
            }
        }
    
        class Test{
            public static void main(String[] args) {
                
            
            OddSum obj=new OddSum();
            obj.Cal();
        }
    }

    
        
        
    
    

