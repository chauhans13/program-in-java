package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.facade.imageEditing.services;

public interface IImageEditorHandler {
    public void editImageProcess(String imagePath, String filterType, int brightness);

    }
