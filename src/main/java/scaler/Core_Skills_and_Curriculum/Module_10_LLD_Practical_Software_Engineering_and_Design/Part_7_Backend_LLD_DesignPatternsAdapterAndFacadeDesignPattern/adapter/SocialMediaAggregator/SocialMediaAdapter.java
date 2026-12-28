package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator;

import java.util.List;

public interface SocialMediaAdapter {
    List<SocialMediaPost> getPosts(Long userId, Long timestamp);
    void postStatus(Long userId, String text);
}