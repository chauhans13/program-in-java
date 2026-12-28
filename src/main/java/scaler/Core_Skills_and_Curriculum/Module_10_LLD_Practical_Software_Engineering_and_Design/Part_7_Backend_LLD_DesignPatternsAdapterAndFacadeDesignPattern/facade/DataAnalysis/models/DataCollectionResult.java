package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.facade.DataAnalysis.models;

import java.util.ArrayList;
import java.util.List;

public class DataCollectionResult {
    private List<Object> data = new ArrayList<>();
    public List<Object> getData() {
        return data;
    }
}