package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.processor;


import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;

public abstract class DocumentProcessor {

    private  String documentName;

    public abstract DocumentType supportsType();
    public abstract void processDocument();

    public DocumentProcessor(String documentName){
        this.documentName = documentName;
    }
    public String getDocumentName() {
        return documentName;
    }
}
