package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryDocument;

public class PresentationDocumentProcessor extends DocumentProcessor{
    //private String documentName;

    public PresentationDocumentProcessor(String documentName) {
        //this.documentName = documentName;
        super(documentName);
    }

    /*public String getDocumentName() {
        return documentName;
    }*/

    public DocumentType supportsType() {
        return DocumentType.PRESENTATION;
    }

    public void processDocument() {
        // Implement presentation document processing logic
        System.out.println("Processing a presentation document: " + getDocumentName());
        // Additional logic for presentation document processing
    }

    public void addSlide() {
        System.out.println("Adding a slide to the presentation.");
    }
}
