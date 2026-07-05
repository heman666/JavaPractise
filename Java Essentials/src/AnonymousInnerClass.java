//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class AnonymousInnerClass {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Animal ani = new Animal();
        ani.makeNoise();

        Animal bear = new Animal() {
            @Override
            void makeNoise() {
                System.out.println("Bear Makes the Noise!!!");
            }
        };

        bear.makeNoise();

    }
}