package FacadeDesignPattern;

public class ComputerFacade {
    private PowerSupply powerSupply;
    private CoolingSystem coolingSystem;
    private CPU cpu;
    private Memory memory;
    private HardDrive hardDrive;
    private BIOS bios;
    private OperatingSystem os;

    public void startComputer(){
        System.out.println("Starting computer......");
        powerSupply.providePower();
        coolingSystem.startFans();
        bios.boot(cpu,memory);
        hardDrive.spinUp();
        os.load();
        System.out.println("Computer booted successfully");
    }
}
