
import java.util.Scanner;

public class Bits {
    public static void main(String[] args) {
        int n=5;
        int pos=2;
        // get bit
        // int bitMask=1<<pos;
        // if((bitMask&n)==0){
        //     System.out.println("Bit is zero");
        // }
        // else{
        //     System.out.println("Bit is one");
        // }



        // set bit
        // int bitMask=1<<pos;
        // int newNum=bitMask|n;
        // System.out.println(newNum);


        // clear bit
        // int bitMask=1<<pos;
        // int notbitmask=~(bitMask);
        // int newNum=notbitmask&n;
        // System.out.println(newNum);


        // update we perform 2 operattions in one set and clear
        int bitMask=1<<pos;
        Scanner sc=new Scanner(System.in);
        int oper=sc.nextInt();
        if(oper==1){
             int newNum=bitMask|n;
        System.out.println(newNum);

        }
        else{
            int notbitmask=~(bitMask);
        int newNum=notbitmask&n;
        System.out.println(newNum);

        }
            
        }
    }
    

