package LeetCode.easy.Find_the_Index_of_the_First_Occurrence_in_a_String;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String haystack = sc.nextLine();
        String needle = sc.nextLine();
        System.out.println(Index(haystack, needle));
        String[] a = "aaaa".split("a");
        System.out.println(a.length);
    }
    public static int Index(String haystack, String needle){
        haystack = haystack.toLowerCase();
        needle = needle.toLowerCase();
        if(haystack.equals(needle)){
            return 0;
        }
        else if(haystack.contains(needle)) {
            String[] current_mas = haystack.split(needle);
            if(current_mas.length==0){
                return 0;
            }
            String current = current_mas[0];
            return current.length();
        }
        return -1;
    }
}
