package DocumentEditor.OptimizedVersion;

public class DocumentEditor {
    private Document doc;

    public DocumentEditor(Document doc) {
        this.doc = doc;
    }

    public void addElements(DocElement element){
        doc.addElement(element);
    }

    public void render(){
        doc.save();
    }
}
