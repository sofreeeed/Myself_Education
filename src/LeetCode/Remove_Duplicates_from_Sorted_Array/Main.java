package LeetCode.Remove_Duplicates_from_Sorted_Array;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args){
        int[] nums = {1,1,3,4,4};
        System.out.println(len(nums));
    }

    public static int len(int[] nums){
        if (nums.length == 1) {
            return 1;
        }
        int k=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[k-1]){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
}
