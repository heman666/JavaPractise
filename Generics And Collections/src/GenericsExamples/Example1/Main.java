package GenericsExamples.Example1;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        GenericClass1<Integer> gC1 = new GenericClass1<Integer>();
        gC1.setValue(100);

        System.out.println(gC1.getValue());


        SubclassExtendGeneric sEG1 = new SubclassExtendGeneric();
        sEG1.setValue("Hello");
        System.out.println(sEG1.getValue());

        GenericClass2 gC2 = new GenericClass2();
        gC2.methodName("Hello", 1);
        gC2.methodName2(Map.of("keyA", "valueA", "keyB", "valueB"));

    }
}
