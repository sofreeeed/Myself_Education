package LeetCode.easy;

public class MySqrt {
    public static void main(String[] args){
        System.out.println(Sqrt(1));
    }
    public static int Sqrt(int x){
        for(int i=1;i<(long)x+1;i++){
            long num = (long) (i + 1) *(i+1);
            if(i*i==x || num>x){
                return i;
            }
        }
        return 0;
    }
}
