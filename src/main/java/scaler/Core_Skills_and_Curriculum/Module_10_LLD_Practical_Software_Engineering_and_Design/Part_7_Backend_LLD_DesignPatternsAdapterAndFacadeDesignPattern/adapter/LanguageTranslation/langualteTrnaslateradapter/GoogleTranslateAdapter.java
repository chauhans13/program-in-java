package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.langualteTrnaslateradapter;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.external.GoogleTranslateApi;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.external.GoogleTranslationRequest;

import java.util.List;

public class GoogleTranslateAdapter implements  TranslationProviderAdapter{

    private final GoogleTranslateApi googleTranslateApi = new GoogleTranslateApi();

    @Override
    public String translate(TranslationRequest translationRequest) {

        return googleTranslateApi.convert(new GoogleTranslationRequest(translationRequest.getText(),translationRequest.getSourceLanguage(),translationRequest.getTargetLanguage(),translationRequest.getConfidenceThreshold()));
    }

    @Override
    public List<String> getLanguages() {
        return googleTranslateApi.getLanguages();
    }
}
