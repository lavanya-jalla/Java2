public class Arr {
    public static void main(String[] args) {
        int sum=0,avg=0;
        // int[] marks=new int[4];
        int marks[]={1,2,3,4,5};

        // marks[0]=99;
        // marks[1]=98;
        // marks[2]=55;

        // System.out.println(marks[0]);
        // System.out.println(marks[1]);
        // System.out.println(marks[2]);
        for(int i=0;i<=3;i++){
            System.out.println(marks[i]);

        }
        sum=marks[0]+marks[1]+marks[3];
        avg=sum/3;
        if(avg>60){
            System.out.println("The student is pass with : "+avg);
            return;
        }
        else{
            System.out.println("the student is not passed");
            return;
        }

    }
    
    
}
