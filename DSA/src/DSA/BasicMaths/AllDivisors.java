package DSA.BasicMaths;

import java.util.HashSet;

public class AllDivisors {
    public static void main(String[] args) {
        int x = 150;
        HashSet<Integer> set = new HashSet<Integer>();
        for(int i = 1; i <= x/i; i++){
            if(x % i == 0){
                set.add(i);
                set.add(x/i);
            }
        }
        System.out.println(set);
    }
}
