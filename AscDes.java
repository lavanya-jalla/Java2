
import java.util.Scanner;

public class AscDes {
    public static void main(String[] args) {
        int size;
        Scanner sc=new Scanner(System.in);
        size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("printing array: ");
        for(int i=0;i<size;i++){
            System.out.println(" "+arr[i]);
        }
        boolean Ascending=true;
        for(int i=0;i<size-1;i++){
            if(arr[i]>arr[i+1]){
                Ascending=false;
            }
        }
        if(Ascending){
            System.out.println("Array is in ascending order");
        }
        else{
            System.out.println("Array is in decending order ");
        }
    }
    
}
