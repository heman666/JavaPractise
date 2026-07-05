package CommandDesignPattern;

public class Client {
    public static void main(String[] args) {
        Light light = new Light();
        Command lightCommand = new LightCommand(light);

        RemoteController controller = new RemoteController(lightCommand);

        controller.press();
        controller.press();
        controller.press();
        controller.press();

    }
}
