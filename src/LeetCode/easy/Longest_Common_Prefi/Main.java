package LeetCode.easy.Longest_Common_Prefi;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = "";
        String[] strs = new String[3];
        int count=0;
        s = sc.nextLine();
        while(!s.equals("0")){
            strs[count] = s;
            count++;
            s = sc.nextLine();
        }
        System.out.println(prefix(strs));
    }

    public static String prefix(String[] strs){
        String pref = "";
        String small = strs[0];
        for (String str : strs) {
            if (small.length() > str.length()) {
                small = str;
            }
        }
        System.out.printf(small);
        for(int i=0;i<small.length();i++){
            boolean isRavn = true;
            String symbol = small.substring(i,i+1);
            for(int j=0;j<strs.length;j++){
                if(!symbol.equals(strs[j].substring(i,i+1))){
                   isRavn = false;
                   break;
                }
            }
            if(!isRavn) break;
            pref+=symbol;
        }
        return pref;
    }
}
