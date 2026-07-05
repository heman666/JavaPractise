package CommandDesignPattern;

public class LightCommand implements Command{
    private Light light;


    public LightCommand(Light light) {
        this.light = light;
    }

    @Override
    public void switchOn() {
        light.on();

    }

    @Override
    public void switchOff() {
        light.off();
    }
}
