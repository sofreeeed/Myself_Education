package LeetCode.medium;

public class String_to_Integer {
    public static void main(String[] args){
        System.out.println(String_to_Integer("2147483648"));
    }
    public static int String_to_Integer(String s){
        s = s.trim();
        if(s.isEmpty()){
            return 0;
        }
        String nw = "";
        boolean isOtriz=false;
        int number = 0;
        if(!"-+1234567890".contains(s.substring(0,1))){
            return 0;
        }
        int index=0;
        while(index!=s.length()){
            if((s.charAt(index) == '-')){
                if(nw.isEmpty()) {
                    System.out.println("1 "+index);
                    isOtriz = true;
                    nw += "/";
                    index++;
                }
                else{
                    System.out.println(3+" "+index);
                    break;
                }
            }
            else if(s.charAt(index) == '+'){
                if(nw.isEmpty()) {
                    nw += "/";
                    index++;
                }
                else{
                    break;
                }
            }
            else if("1234567890".contains(s.substring(index,index+1))){
                nw+="/";
                char num = s.charAt(index);

                if(number>Integer.MAX_VALUE/10 || (number==Integer.MAX_VALUE/10 && Integer.parseInt(String.valueOf(num))>7)){
                    return isOtriz ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                }
                number = number*10 + Integer.parseInt(String.valueOf(num));
                index++;
            }
            else{
                break;
            }
        }
        System.out.println(isOtriz+" "+number);
        if(isOtriz){
            number =  -1*number;
        }
        return number;
    }
}
