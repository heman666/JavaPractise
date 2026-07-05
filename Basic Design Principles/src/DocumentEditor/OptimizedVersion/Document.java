package DocumentEditor.OptimizedVersion;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Document {
    private ArrayList<DocElement> elements = new ArrayList<>();
    private String renderInfo = "";

    public void addElement(DocElement element){
        elements.add(element);
    }

    public String renderContext(){
        for(DocElement element: elements){
            this.renderInfo += element.render();
        }
        return this.renderInfo;
    }

    public void save(){
        System.out.println(this.renderContext());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("./document.txt", true))) {
            writer.write(this.renderContext());
            writer.newLine(); // Adds a new line after the text
            System.out.println("Text successfully written to the file.");
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
