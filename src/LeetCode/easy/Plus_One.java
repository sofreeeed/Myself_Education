package LeetCode.easy;

public class Plus_One {
    public static void main(String args){
        System.out.println();
    }
    public static int[] Plus_One(int[] digits){
        int index = digits.length-1;
        boolean isFull=false;
        while(true) {
            if (digits[index] != 9) {
                digits[index]++;
                break;
            }
            else{
                digits[index]=0;
                if(index==0) {
                    isFull=true;
                    break;
                }
                index--;
            }
        }
        if(isFull){
            int[] new_digits = new int[digits.length+1];
            new_digits[0] =1;
            for(int i=1;i<new_digits.length;i++){
                new_digits[i] = 0;
            }
            digits = new_digits;
        }
        return digits;
    }
}
