package DSA.BasicMaths;

public class ReverseANumber {
    public static void main(String[] args) {
        int num = 1234567899;
        System.out.println(reverse(num));
    }

    public static int reverse(int x) {
        int res = 0;
        boolean isNeg = false;
        if(x < 0){
            isNeg = true;
            x = -1*x;
        }
        if(x == 0){
            return 0;
        }

        while(x > 0){
            int remainder = x%10;
            if(res > Integer.MAX_VALUE/10){
                return 0;
            }
            res = res*10 + remainder;
            x = x/10;
        }

        return isNeg ? -1*res : res;
    }
}
