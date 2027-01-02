package LeetCode.medium;

public class Find_first_and_last_position_of_elements_in_sorted_array {
    static void main(String[] args){
        int[] nums = new int[]{5,7,7,8,8,10};
        int[] ans = searchRange(nums, 8);
        for(int i: ans){
            System.out.print(i+" ");
        }
    }

    static int[] searchRange(int[] nums, int target){
        if(nums.length==0){
            return new int[]{-1, -1};
        }
        int min=0;
        int max=nums.length-1;
        int ads=0;
        while(min!=max){
            ads = (min+max)/2;
            if(target==nums[ads]){
                break;
            }
            else if(nums[ads]>target){
                max = ads-1;
            }
            else min=ads+1;
            ads=-1;
        }
        if(ads==-1){
            return new int[]{-1,-1};
        }
        min=0;
        max=ads-1;
        int left=0;
        while(nums[left]!=target){
            left= (min+max)/2;
            if(nums[left])

        }

        return new int[]{min,max};
    }
}
