import java.util.Scanner;

public class PnZ {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int postive=0,negative=0,zero=0;
        int choice;
        do { 
            int num=sc.nextInt();
            if(num==0){
                zero++;
            }
            else if(num>0){
                postive++;
            }
            else{
                negative++;
            }
            System.out.println("do you want to continue? (y/n): ");
            choice=sc.next().charAt(0);
        } while (choice=='y'|| choice=='Y');
        System.out.println("Result");
        System.out.println("positive"+postive);
        System.out.println("negative"+negative);
        System.out.println("zero"+zero);
        sc.close();

    }
}
