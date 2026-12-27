package LeetCode.medium;

public class String_to_Integer {
    public static void main(String[] args){
        System.out.println(String_to_Integer("9223372036854775808"));
    }
    public static int String_to_Integer(String s){
        s = s.trim();
        if(s.isEmpty()){
            return 0;
        }
        String nw = "";
        boolean isOtriz=false;
        long number = 0;
        if(!"-+1234567890".contains(s.substring(0,1))){
            return 0;
        }
        for(int i=0;i<s.length();i++){
            if((s.charAt(i) == '-')){
                if(nw.isEmpty()) {
                    System.out.println("1");
                    isOtriz = true;
                    nw += "/";
                }
                else{
                    break;
                }
            }
            else if(s.charAt(i) == '+'){
                if(nw.isEmpty()) {
                    nw += "/";
                }
                else{
                    break;
                }
            }
            else if("1234567890".contains(s.substring(i,i+1))){
                nw+="/";
                char num = s.charAt(i);
                if(num=='0'){
                    number = number*10;
                }
                if(num=='1'){
                    number = number*10 + 1;
                }
                if (num == '2') {
                    number = number * 10 + 2;
                }
                if (num == '3') {
                    number = number * 10 + 3;
                }
                if (num == '4') {
                    number = number * 10 + 4;
                }
                if (num == '5') {
                    number = number * 10 + 5;
                }
                if (num == '6') {
                    number = number * 10 + 6;
                }
                if (num == '7') {
                    number = number * 10 + 7;
                }
                if (num == '8') {
                    number = number * 10 + 8;
                }
                if (num == '9') {
                    number = number * 10 + 9;
                }
            }
            else{
                break;
            }
        }
        System.out.println(isOtriz+" "+number);
        if(isOtriz){
            number = -1*number;
        }
        System.out.println(number);
        if(number>Integer.MAX_VALUE){
            return Integer.MAX_VALUE;
        }
        else if(number<Integer.MIN_VALUE){
            return Integer.MIN_VALUE;
        }
        else{
            return (int)number;
        }
    }
}
