package DSA.BasicMaths;

public class ArmstrongNumbers {
    public static void main(String[] args) {
        int x = 371;
        System.out.println(isArmstrongNumber(x));
    }

    public static boolean isArmstrongNumber(int x){
        double numOfDigits = Math.floor(Math.log10(x)) + 1;
        double res = 0;
        int num = x;
        while(num > 0){
            double remainder = num%10;
            res += Math.pow(remainder, numOfDigits);
            num /= 10;
        }
        return res == x;
    }
}
