package LeetCode.medium;

public class Container_With_Most_Water {
    public static void main(String[] args){
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(maxArea(height));
    }
    public static int maxArea(int[] height){
        int[] diapazon = new int[2];
        int area=0;
        for(int i=0;i<height.length;i++){
            for(int j=i+1;j<height.length;j++){
                int mn = height[i]<height[j] ? height[i] : height[j];
                int cur_area = mn*(j-i);
                if(cur_area>area){
                    area = cur_area;
                    System.out.println(i+" "+j);
                }
            }
        }
        return area;
    }
}
