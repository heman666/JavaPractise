package CommandDesignPattern;

public class RemoteController {
    private Command lightCommand;
    public Boolean isOn;

    public RemoteController(Command lightCommand) {
        this.lightCommand = lightCommand;
        this.isOn = false;
    }

    public void press(){
        if(this.isOn){
            this.lightCommand.switchOff();
            this.isOn = false;
        }
        else{
            this.lightCommand.switchOn();
            this.isOn = true;
        }
    }

}
