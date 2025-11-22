
import java.util.Scanner;

public class IndArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of elements");
        int size=sc.nextInt();
        System.out.println("enter numbers");
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("printing numbers:");
        for(int i=0;i<arr.length;i++){
            System.out.print(" "+arr[i]);
            

        }
        System.out.println("\n enter the number you want to check");
        int n=sc.nextInt();
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(n==arr[i]){
                System.out.println("Found: "+i);
                found=true;
                return;
                
            }
        }
            if(!found)
            System.out.println("not found");
            
        }
        

    
}
