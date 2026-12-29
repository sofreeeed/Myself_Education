package LeetCode.medium;

import java.awt.desktop.PreferencesEvent;

public class Longest_Palindromic_Substring {
    public static void main(String[] args) {
        System.out.println("qwert".substring(0,3));
        System.out.println(max_len_palindrome("civilwartestingwhetherthatnaptionoranynartionsoconceivedandsodedicatedcanlongendureWeareqmetonagreatbattlefiemldoftzhatwarWehavecometodedicpateaportionofthatfieldasafinalrestingplaceforthosewhoheregavetheirlivesthatthatnationmightliveItisaltogetherfangandproperthatweshoulddothisButinalargersensewecannotdedicatewecannotconsecratewecannothallowthisgroundThebravelmenlivinganddeadwhostruggledherehaveconsecrateditfaraboveourpoorponwertoaddordetractTgheworldadswfilllittlenotlenorlongrememberwhatwesayherebutitcanneverforgetwhattheydidhereItisforusthelivingrathertobededicatedheretotheulnfinishedworkwhichtheywhofoughtherehavethusfarsonoblyadvancedItisratherforustobeherededicatedtothegreattdafskremainingbeforeusthatfromthesehonoreddeadwetakeincreaseddevotiontothatcauseforwhichtheygavethelastpfullmeasureofdevotionthatweherehighlyresolvethatthesedeadshallnothavediedinvainthatthisnationunsderGodshallhaveanewbirthoffreedomandthatgovernmentofthepeoplebythepeopleforthepeopleshallnotperishfromtheearth"));
    }
    public static String max_len_palindrome(String s) {
        String max_s="";
        while(true){
            if(s.length()==1 && max_s.length()==0){
                return s;
            }
            String cur_s=s.substring(0, max_s.length());
            for(int i=cur_s.length();i<s.length();i++){
                cur_s+=s.charAt(i);
                boolean isRev=true;
                if(cur_s.length()>max_s.length()){
                    for(int j=0;j<cur_s.length()/2;j++){
                        if(cur_s.charAt(j)!=cur_s.charAt(cur_s.length()-j-1)){
                            isRev=false;
                            break;
                        }
                    }
                    if(isRev){
                        max_s=cur_s;
                    }
                }
            }
            s=s.substring(1, s.length());
            if(max_s.length()>s.length()){
                break;
            }
        }
        return max_s;
    }

    public static String reverse(String s){
        String s1 ="";
        for(int i=s.length()-1;i>-1;i--){
            s1+=s.charAt(i);
        }
        return s1;
    }
}
