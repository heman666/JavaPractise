package LLLCaseStudies.BasicDocEditor.Version1;

import java.util.ArrayList;
import java.util.List;

public class DocumentEditor {
    private List<String> elements = new ArrayList<>();

    public void addImage(String path){
        this.elements.add(path);
    }

    public void addText(String text){
        this.elements.add(text);
    }

    public void render(){
        for(String element: elements){
            System.out.println(element);
        }
    }

    public void saveTo(){
        System.out.println("Saved to a file!");
    }

}
