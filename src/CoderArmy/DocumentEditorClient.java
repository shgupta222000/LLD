package CoderArmy;


import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

interface DocumentElement{
    public abstract String render();

}
class TextElement implements DocumentElement{
    private String text;
    public TextElement(String text)
    {
        this.text= text;
    }

    @Override
    public String render() {
        return text;
    }
}
class ImageElement implements DocumentElement{
    private String imagePath;
    public ImageElement(String imagePath)
    {
        this.imagePath=imagePath;
    }
    @Override
    public String render()
    {
        return "[image :" +imagePath+ "]";
    }

}

class NewLineElement implements DocumentElement{
    @Override
    public String render()
    {
        return "\n";
    }
}
class TabSpaceElement implements DocumentElement{
    @Override
    public String render()
    {
        return"\t";
    }
}
class Document{
    private List<DocumentElement>documentElements =new ArrayList<>();
    public void addElement(DocumentElement element)
    {
        documentElements.add(element);
    }
    public String render()
    {
        StringBuilder result = new StringBuilder();
        for(DocumentElement element :documentElements)
        {
            result.append(element.render());
        }
        return result.toString();
    }

}

interface Persistance{
    void save(String data);
}

class FileStorage implements Persistance
{
    @Override
    public void save(String data)
    {
        try {
            FileWriter outFile = new FileWriter("docoument.txt");
            outFile.write(data);
            outFile.close();
            System.out.println("Document Saved to document.txt");
        } catch (IOException e) {
            System.out.println("unable to open file for write");
        }

    }
}

class DBStorage implements Persistance{
    @Override
    public void save(String data)
    {
        //Save to Db
    }
}
class DocumentEditor {

    private Document document;
    private Persistance storage;
    private String rendererdDocument="";

    public DocumentEditor(Document document, Persistance storage)
    {
        this.document=document;
        this.storage=storage;
    }
    public void addText(String text)
    {
        document.addElement(new TextElement(text));

    }
    public void addImage(String imagePath)
    {
        document.addElement(new ImageElement(imagePath));
    }
    public void addNewLine()
    {
        document.addElement(new NewLineElement());
    }
    public void addTabSpace()
    {
        document.addElement(new TabSpaceElement());
    }
    public String renderDocument()
    {
        if(rendererdDocument !=null || rendererdDocument.isEmpty())
        {
            rendererdDocument =document.render();
        }
        return rendererdDocument;
    }
    public void saveDocument()
    {
        storage.save(rendererdDocument);
    }
}

public class DocumentEditorClient {
    public static void main(String[] args) {
        Document document = new Document();
        Persistance persistance = new FileStorage();

        DocumentEditor editor = new DocumentEditor(document,persistance);

        editor.addText("Hello, World");
        editor.addNewLine();
        editor.addText("This is a real world document Editor.");
        editor.addNewLine();
        editor.addTabSpace();
        editor.addText("Indented text after a tab space.");
        editor.addNewLine();
        editor.addImage("Picture.jpg");

        System.out.println(editor.renderDocument());

        editor.saveDocument();
    }

}
