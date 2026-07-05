package Reflection.Ex2;

import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Class eagleClass = Eagle.class;
        System.out.println(eagleClass.getName());
        System.out.println(Modifier.toString(eagleClass.getModifiers()));

        System.out.println(Arrays.toString(eagleClass.getMethods()));
        System.out.println(Arrays.toString(eagleClass.getDeclaredMethods()));

    }
}
