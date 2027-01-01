package LeetCode.medium;

public class Divide_Two_Integers {
    public static void main(String[] args){

        System.out.println(divide(-7,3));
    }

    public static int divide(int dividend, int divisor){
        if(divisor==1){
            return dividend;
        }
        else if(divisor==-1 ){
            if(dividend==Integer.MIN_VALUE){
                return Integer.MAX_VALUE;
            }
            return -dividend;
        }
        int count=0;
        if((dividend>0 && divisor>0)) {
            while (dividend >= divisor) {
                count++;
                dividend -= divisor;
            }
            return count;
        }
        else if((dividend<0 && divisor<0)){
            while (dividend <= divisor) {
                count++;
                dividend -= divisor;
            }
            return count;
        }
        else if(dividend>0 && divisor<0){
            while (dividend >= 0) {
                count--;
                dividend += divisor;
                System.out.println(dividend);
            }
            return count+1;
        }
        else{
            while (dividend <= 0) {
                count--;
                dividend += divisor;
            }
            return count+1;
        }
    }
}
