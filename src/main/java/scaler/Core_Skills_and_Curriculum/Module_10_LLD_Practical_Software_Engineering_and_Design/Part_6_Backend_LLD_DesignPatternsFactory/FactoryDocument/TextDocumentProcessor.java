package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryDocument;

public class TextDocumentProcessor extends DocumentProcessor{
   // private String documentName;

    public TextDocumentProcessor(String documentName) {

        //this.documentName = documentName;
        super(documentName);
    }

    /*public String getDocumentName() {
        return documentName;
    }*/

    public DocumentType supportsType() {
        return DocumentType.TEXT;
    }

    public void processDocument() {
        // Implement text document processing logic
        System.out.println("Processing a text document: " + getDocumentName());
        // Additional logic for text document processing
    }
}