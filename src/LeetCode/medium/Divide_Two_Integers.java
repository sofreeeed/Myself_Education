package LeetCode.medium;

public class Divide_Two_Integers {
    public static void main(String[] args){
        System.out.println(divide(7,-3));
    }

    public static int divide(int dividend, int divisor){
        int count=0;
        boolean isOtric=false;
        if((dividend*(-1)>0 && divisor>0)||(dividend*(-1)<0 && divisor<0)){
            dividend = dividend>0 ? dividend : -1*dividend;
            divisor = divisor>0 ? divisor : -1*divisor;
            isOtric=true;
        }
        while(dividend>divisor){
            count++;
            dividend-=divisor;
        }
        if(isOtric){
            return -1*count;
        }
        return count;
    }
}
