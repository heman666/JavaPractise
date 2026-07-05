package EnumExamples;

public class Main {
    public static void main(String[] args) {
        System.out.println(NormalEnuClass.MONDAY);

        for(NormalEnuClass sample : NormalEnuClass.values()){
            System.out.println(sample + " -> " + sample.ordinal());
        }

    }
}
