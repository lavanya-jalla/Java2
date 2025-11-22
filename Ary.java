
import java.util.Scanner;

public class Ary {
    public static void main(String[] args) {
       int sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array size");
        int size=sc.nextInt();
        int numbers[]=new int[size];
        System.out.println("enter array elements");
        for(int i=0;i<size;i++){
            numbers[i]=sc.nextInt();

        }
        System.out.println("printing array of elements");
        for(int i=0;i<size;i++){
           
            System.out.print(" "+numbers[i]);
        }
        for(int i=0;i<size;i++){

        
        if(i%2==0){
            sum=sum+numbers[i];
        }
        }
        System.out.println("\n even indexes sum: "+sum);
        boolean found = false;
        for(int i=0;i<size;i++){
        if(sum==numbers[i]){
            System.out.println("target found: "+i);
            found=true;
        }
    }
    if(!found){
            System.out.println("not found");
        }
    }
    }

    
    

