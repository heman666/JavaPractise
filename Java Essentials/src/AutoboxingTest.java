public class AutoboxingTest {
    private int c1;
    private Integer c2;

    public static void main(String[] args) {
        Integer i = 0;
        i++;
        System.out.println(i);

        Integer i2 = i;
        System.out.println(i2);

        autoBox1(i2);

        AutoboxingTest box = new AutoboxingTest();
        box.go();
    }

    public static void autoBox1(Integer i){
        System.out.println(i);
    }

    public void go(){
        c2 = c1;
        System.out.println("From go function");
        System.out.println(c2);
        System.out.println(c1);
    }
}
