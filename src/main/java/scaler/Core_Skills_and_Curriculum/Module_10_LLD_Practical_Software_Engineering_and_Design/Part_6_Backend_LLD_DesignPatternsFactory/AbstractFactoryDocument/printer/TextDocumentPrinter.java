package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.printer;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.processor.DocumentProcessor;

public class TextDocumentPrinter extends DocumentPrinter{

    public TextDocumentPrinter(DocumentProcessor documentProcessor) {
        super(documentProcessor);
    }

    @Override
    public void printDocument() {
        System.out.println("Print Document");
    }

    @Override
    public DocumentType supportsType() {
        return DocumentType.TEXT;
    }
}
