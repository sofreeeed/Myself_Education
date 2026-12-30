package LeetCode.medium;

public class Next_Permutation {
    public static void main(String[] args){
        int sum=0;
        for(int i=1;i<366;i++){
            sum+=i;
        }
        System.out.println(sum);
    }

    public static int[] nextPermutation(int[] nums){
        int max=nums[0];
        int index=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
                index=i;
            }
        }
        if(index==0){
            int cur=nums[nums.length-1];
            nums[nums.length-1] = max;
            nums[0]=cur;
            return nums;
        }
        int cur = nums[index-1];
        nums[index-1] = max;
        nums[index]=cur;
        return nums;
    }
}
