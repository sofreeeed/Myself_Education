package LeetCode.easy.Palindrome_Number;

public class Palindrome {

    public static boolean isPalindrome(int x){
        String num = x+"";
        String first = num.substring(0,num.length()/2);
        String second;
        if(num.length()%2==0){
            second = num.substring(num.length()/2);
        }
        else{
            second = num.substring(num.length()/2+1);
        }
        boolean isP=true;
        for(int i=0;i<first.length();i++){
            if(!first.substring(i,i+1).equals(second.substring(second.length()-i-1,second.length()-i))){
                isP=false;
                break;
            }

        }
        return isP;

    }
}
