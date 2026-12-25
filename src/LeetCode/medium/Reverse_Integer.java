package LeetCode.medium;

public class Reverse_Integer {
    public static void main(String[] args){
        System.out.println(Reverse(-2147483412));
    }
    public static int Reverse(int x){
        if(x==Integer.MAX_VALUE || x==Integer.MIN_VALUE){
            return 0;
        }
        int x2=0;
        while(x!=0){
            if((x2>Integer.MAX_VALUE /10 && x!=0) || (x2==Integer.MIN_VALUE /10 && x>7)){
                System.out.println(1+" "+x2);
                return 0;
            }
            System.out.println(2+" "+x2+" "+Integer.MIN_VALUE+" "+x);
            if((x2<Integer.MIN_VALUE/10) || (x2==Integer.MIN_VALUE/10 && x<=-8)){
                System.out.println(2+" "+x2+" "+Integer.MIN_VALUE+" "+x);
                return 0;
            }
            x2=x2*10+x%10;
            x/=10;
        }
        return x2;
    }
}
