package LeetCode.easy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Two_Sum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<Integer> nums= new ArrayList<>();
        int[] index = new int[2];
        System.out.println("enter target");
        int target = sc.nextInt();
        System.out.println("enter numbers");
        int s=sc.nextInt();
        while(s!=0){
            nums.add(s);
            s=sc.nextInt();
        }
        boolean c = false;
        for(int i=0;i<nums.size();i++){
            index[0] = i;
            for(int j=(i+1);j<nums.size();j++){
                if(nums.get(i)+nums.get(j)== target){
                    index[1] = j;
                    c= true;
                    break;
                }
            }
            if(c){
                break;
            }
        }
        System.out.println(index[0]+ " "+ index[1]);
    }
}
