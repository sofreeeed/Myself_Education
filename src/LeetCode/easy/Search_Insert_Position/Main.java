package LeetCode.easy.Search_Insert_Position;

public class Main {
    public static void main(String[] args){

    }
    public static int Position(int[] nums, int target){
        if(target>nums[nums.length-1]){
            return nums.length;
        }
        else if(target<nums[0]){
            return 0;
        }
        int index=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target || nums[i]>target){
                index = i;
                break;
            }
        }
        return index;
    }
}
