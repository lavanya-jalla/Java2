import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> nums=new ArrayList<Integer>();

        //add elements
        nums.add(10);
        nums.add(40);
        nums.add(20);
        System.out.println(nums);

        //get elements
        int ele=nums.get(2);
        System.out.println(ele);

        //set means update value
        nums.set(1,7);
        System.out.println(nums);

        //add means we add at that particular index

        nums.add(2,15);
        System.out.println(nums);

        //size of list
        int size=nums.size();
        System.out.println(size);

        //using loop
        for(int i=0;i<nums.size();i++){
            System.out.print(nums.get(i));

        }
        System.out.println();


        //sort
        Collections.sort(nums);
        System.out.println(nums);

    }
    
}
