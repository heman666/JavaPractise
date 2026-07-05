package DocumentEditor.UnOptimized;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DocumentEditor {
    private ArrayList<String> elements = new ArrayList<>();
    private String finalRenderedString = "";

    public void addText(String text){
        elements.add(text);
    }

    public void addImage(String text){
        elements.add(text);
    }

    public String renderInfo(){
        if(this.finalRenderedString.isEmpty()){
            for(String element : elements){
                if(element.endsWith(".jpg") && element.length() > 4){
                    this.finalRenderedString += "[Image Render -> " + element + "]" + "\n";

                }
                else{
                    this.finalRenderedString += (element + "\n");
                }
            }
        }
        return this.finalRenderedString;
    }

    public void renderDoc(){
        System.out.println(this.finalRenderedString);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("./document.txt", true))) {
            writer.write(this.finalRenderedString);
            writer.newLine(); // Adds a new line after the text
            System.out.println("Text successfully written to the file.");
        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        DocumentEditor docEd = new DocumentEditor();
        docEd.addText("Hemanth is a budding coder");
        docEd.addText("And now he is learning design patterns and LLD");

        docEd.addImage("https://hemanth1.jpg");
        docEd.addImage("https://hemanth2.jpg");

        docEd.renderInfo();

        docEd.renderDoc();
    }

}
