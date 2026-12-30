package LeetCode.medium;

import java.util.ArrayList;
import java.util.List;

public class Letter_Combinations_of_a_Phone_Number {
    static void main(String[] args){
        System.out.println(combinations("22"));
    }
    static List<String> combinations(String s){
        String[] Num = {"","","abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        if(s.length()==1){
            return List.of(Num[Integer.parseInt(s)].split(""));
        }
        List<String> mas = new ArrayList<>();
        String[] code = new String[s.length()];
        int[] len =  new int[code.length+1];

        for(int i=0;i<s.length();i++){
            len[i]=0;
            code[i] = Num[Integer.parseInt(String.valueOf(s.charAt(i)))];
        }
        mas = rec(mas, code,len);
        return mas;
    }

    static List<String> rec(List<String> list, String[] s, int[] len){
        if(len[0]==1){
            return list;
        }
        String str="";
        for(int i=0;i<s.length;i++){
            str+=s[i].charAt(len[i+1]);
        }
        list.add(str);
        len[len.length-1]++;
        for(int i=s.length-1;i>-1;i--){
            if(s[i].length()==len[i+1]){
                len[i+1]=0;
                len[i]++;
            }
        }
        return rec( list, s, len);
    }
}
