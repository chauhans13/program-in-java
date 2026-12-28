package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.external.GoogleTranslationRequest;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.langualteTrnaslateradapter.GoogleTranslateAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.langualteTrnaslateradapter.MicorsoftTranslateAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.langualteTrnaslateradapter.TranslationProviderAdapter;

public class Plateform {

    public static TranslationProviderAdapter getProvider(String provider){
        if (provider.equals("google")) {
            return new GoogleTranslateAdapter();
        } else if (provider.equals("microsoft")) {
            return new MicorsoftTranslateAdapter();
        }
        return null;
    }
}
