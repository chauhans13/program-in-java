package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.parser;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryDocument.DocumentType;

public abstract class DocumentParser {

    public String path;

    public abstract void parseDocument();
    public abstract DocumentType supportsType();

    DocumentParser(String path){
        this.path = path;
    }

    public String getPath(){
        return path;
    }
}
