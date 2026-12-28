package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.LanguageTranslation.external;

public class ApiUtils {
    
    public static void logGoogleGetSupportedLanguages() {
        System.out.println("Getting supported languages from Google Translate API");
    }

    public static void logGoogleTranslate() {
        System.out.println("Translating text using Google Translate API");
    }

    public static void logMicrosoftGetSupportedLanguages() {
        System.out.println("Getting supported languages from Microsoft Translator API");
    }

    public static void logMicrosoftTranslate() {
        System.out.println("Translating text using Microsoft Translator API");
    }

}