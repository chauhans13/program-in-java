package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.langualteTrnaslateradapter;

import java.util.List;

public interface TranslationProviderAdapter {

    public String translate(TranslationRequest translationRequest);
    public List<String> getLanguages();

}