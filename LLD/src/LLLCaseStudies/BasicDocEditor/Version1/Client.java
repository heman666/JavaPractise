package LLLCaseStudies.BasicDocEditor.Version1;

public class Client {
    public static void main(String[] args) {
        DocumentEditor documentEditor = new DocumentEditor();
        documentEditor.addImage("/Hemanth/BestPic1");
        documentEditor.addText("The beat picture");

        documentEditor.render();
        documentEditor.saveTo();
    }
}
