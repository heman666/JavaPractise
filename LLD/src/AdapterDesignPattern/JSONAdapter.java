package AdapterDesignPattern;

public class JSONAdapter implements IAdapter{
    private IThirdParty xmlProvider;

    public JSONAdapter(IThirdParty xmlProvider) {
        this.xmlProvider = xmlProvider;
    }

    @Override
    public void getJSON() {
        String xmlData = this.xmlProvider.getXML();
        System.out.println("Received XML Data. Will work on converting it to JSON Data");
        System.out.println("Returned JSON Data");
    }
}
