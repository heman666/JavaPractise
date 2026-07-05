package AdapterDesignPattern;

public class XMLProvider implements IThirdParty{
    @Override
    public String getXML() {
        System.out.println("Sending XML Data!!!!");
        return "XMLData";
    }
}
