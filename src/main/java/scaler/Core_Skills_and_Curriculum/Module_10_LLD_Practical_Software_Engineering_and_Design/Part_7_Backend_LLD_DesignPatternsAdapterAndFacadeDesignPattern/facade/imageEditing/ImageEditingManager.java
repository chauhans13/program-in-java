package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.facade.imageEditing;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.facade.imageEditing.models.Image;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.facade.imageEditing.services.*;

public class ImageEditingManager {

    private final IImageEditorHandler iImageEditorHandler;

    public ImageEditingManager(ImageLoader imageLoader, FilterService filterService, ImageModifier imageModifier, ImageWriter imageWriter, AnalyticsService analyticsService) {
        this.iImageEditorHandler = new IImageEditorHandlerImpl(imageLoader,filterService,imageModifier,imageWriter,analyticsService);
    }

    public void editImage(String imagePath, String filterType, int brightness) {
        iImageEditorHandler.editImageProcess(imagePath,filterType,brightness);

    }

}