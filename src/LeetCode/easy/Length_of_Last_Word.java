package LeetCode.easy;

import java.util.Scanner;

public class Length_of_Last_Word {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s  = sc.nextLine();
        System.out.println(Len(s));
    }
    public static int Len(String s){
        if(s.trim().isEmpty()){
            return 0;
        }
        else{
            String[] cur = s.trim().split(" ");
            String curren="";
            String current = "";
            for(int i = 0; i< cur.length; i++){
                if(cur[i].length()==0){
                    continue;
                }
                current = cur[i];
            }
            return current.length();
        }
    }
}
