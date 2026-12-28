package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryDocument;

public class DocumentProcessorFactory {

    public static DocumentProcessor createDocumentProcessor(DocumentType documentType, String documentName) {
        return switch (documentType) {
            case TEXT -> new TextDocumentProcessor(documentName);
            case PRESENTATION -> new PresentationDocumentProcessor(documentName);
            case SPREAD_SHEET -> new SpreadsheetDocumentProcessor(documentName);
            default -> throw new IllegalArgumentException("Unsupported document type: " + documentType);
        };
    }

}
