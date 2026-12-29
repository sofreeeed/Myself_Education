package LeetCode.medium;

public class Container_With_Most_Water {
    public static void main(String[] args){
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(maxArea(height));
    }
    public static int maxArea(int[] height){
        int[] diapazon = new int[2];
        int area=0;
        int left=0;
        int right=height.length-1;
        while(left!=right){
            int cur_area=(right-left)*Math.min(height[left], height[right]);
            if(cur_area>area){
                area = cur_area;
            }
            if(Math.min(height[left], height[right])==height[left]){
                left++;
            }
            else right--;
        }
        return area;
    }
}
