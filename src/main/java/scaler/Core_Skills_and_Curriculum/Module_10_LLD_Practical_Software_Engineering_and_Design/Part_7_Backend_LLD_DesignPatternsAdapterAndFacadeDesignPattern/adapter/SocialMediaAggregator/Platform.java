package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.socialMediaAdapters.FacebookSocialMediaAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.socialMediaAdapters.TwitterSocialMediaAdapter;

public class Platform {

    public SocialMediaAdapter getSocialMedia(String platform){
        if(platform=="facebook"){
            return new FacebookSocialMediaAdapter();
        }
        else if(platform=="twitter"){
            return new TwitterSocialMediaAdapter();
        }
        return null;
    }
   
}