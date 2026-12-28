package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.parser;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;

public class SpreadsheetDocumentParser extends DocumentParser{

    @Override
    public void parseDocument() {
        System.out.println("Create Spreadsheet Document Parsar");
    }

    @Override
    public DocumentType supportsType() {
        return DocumentType.SPREAD_SHEET;
    }

    public SpreadsheetDocumentParser(String documentName){
        super(documentName);
    }


}
