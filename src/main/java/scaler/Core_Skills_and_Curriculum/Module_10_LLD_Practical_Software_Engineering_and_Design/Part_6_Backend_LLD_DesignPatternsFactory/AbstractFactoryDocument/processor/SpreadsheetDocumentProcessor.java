package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.processor;


import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;

public class SpreadsheetDocumentProcessor extends DocumentProcessor {

    //private String documentName;
    public SpreadsheetDocumentProcessor(String documentName) {
        //this.documentName = documentName;
        super(documentName);
    }

   /* @Override
    public String getDocumentName() {
        return super.documentName;
    }*/

    public DocumentType supportsType() {
        return DocumentType.SPREAD_SHEET;
    }

    public void processDocument() {
        //Implement spreadsheet document processing logic
        System.out.println("Processing a spreadsheet document: " + getDocumentName());
        // Additional logic for spreadsheet document processing
    }

    public void performDataAnalysis() {
        System.out.println("Performing data analysis on the spreadsheet.");
    }
}