package DSA.BasicMaths;

public class CountDigits {
    public static void main(String[] args) {
        int x = 123;

        if(x == 0){
            System.out.println(1);
            return;
        }

        int x2 = 18535343;

        System.out.println(Math.floor(Math.log10(x2)) + 1);

        int count = 0;
        while(x > 0){
            x = x/10;
            count++;
        }

        System.out.println(count);
    }
}
