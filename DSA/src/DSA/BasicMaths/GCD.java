package DSA.BasicMaths;

public class GCD {
    public static void main(String[] args) {
        int x = 100;
        int y = 25;
        if(x == y){
            System.out.println(x);
        }

        System.out.println(gcd(x,y));
    }

    public static int gcd(int x, int y){
        if(y == 0){
            return x;
        }
        if(x < y){
            return gcd(x,y%x);
        }
        else{
            return gcd(y, x%y);
        }
    }
}
