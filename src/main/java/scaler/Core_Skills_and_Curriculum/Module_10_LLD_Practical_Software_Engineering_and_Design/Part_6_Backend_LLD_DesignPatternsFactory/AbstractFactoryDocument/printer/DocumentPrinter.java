package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.printer;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.processor.DocumentProcessor;

public abstract class DocumentPrinter {
    private final DocumentProcessor processor;

    DocumentPrinter(DocumentProcessor documentProcessor){
        this.processor = documentProcessor;
    }
    public DocumentProcessor getProcessor() {
        return processor;
    }
    public abstract void printDocument();

    public abstract DocumentType supportsType();
}
