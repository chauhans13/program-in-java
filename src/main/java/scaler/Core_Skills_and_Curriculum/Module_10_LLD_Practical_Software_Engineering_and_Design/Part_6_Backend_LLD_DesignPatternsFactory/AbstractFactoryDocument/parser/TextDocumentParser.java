package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.parser;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;

public class TextDocumentParser extends DocumentParser{

    public TextDocumentParser(String path){
        super(path);
    }
    @Override
    public void parseDocument() {
        System.out.println("Create Text Document Parsar");
    }

    @Override
    public DocumentType supportsType() {
        return DocumentType.TEXT;
    }
}
