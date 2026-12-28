package LeetCode.easy.Valid_Parentheses;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(iSValid(s));
    }
    public static boolean iSValid(String s){
        Stack<String> sk = new Stack<>();
        boolean isVal = true;
        int count1=0;
        int count2=0;
        for (int i = 0; i < s.length(); i++) {
            String current = s.substring(i, i + 1);
            if (current.equals("(") || current.equals("{") || current.equals("[")) {
                sk.add(current);
                count1++;
            } else {
                count2++;
                if (!sk.isEmpty()) {

                    if (!((current.equals(")") && sk.peek().equals("(")) || (current.equals("]") && sk.peek().equals("[")) || (current.equals("}") && sk.peek().equals("{")))) {
                        System.out.println(current + " " + sk.peek());
                        sk.pop();
                        isVal = false;
                        break;
                    } else sk.pop();
                }
                else isVal=false;
            }
        }
        if(count1!=count2){
            return false;
        }
        return isVal;

    }
}
