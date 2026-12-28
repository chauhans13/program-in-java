package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.socialMediaAdapters;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.SocialMediaAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.SocialMediaPost;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.external.FacebookApi;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.external.FacebookPost;

import java.util.ArrayList;
import java.util.List;

public class FacebookSocialMediaAdapter implements SocialMediaAdapter {

    private FacebookApi facebookApi = new FacebookApi();

    @Override
    public List<SocialMediaPost> getPosts(Long userId, Long timestamp) {
        // TODO Auto-generated method stub
        List<FacebookPost> posts = facebookApi.fetchFacebookPosts(userId, timestamp);
        return convertToSocialMediaPost(posts);
    }

    private List<SocialMediaPost> convertToSocialMediaPost(List<FacebookPost> posts) {
        List<SocialMediaPost> socialMediaPosts = new ArrayList<>();
        for(FacebookPost post: posts){
            SocialMediaPost socialMediaPost = new SocialMediaPost(post.getId(), post.getStatus(), post.getUserId(), post.getTimestamp());
            socialMediaPosts.add(socialMediaPost);
        }
        return socialMediaPosts;
    }

    @Override
    public void postStatus(Long userId, String text) {
        // TODO Auto-generated method stub
        facebookApi.postFacebookStatus(userId, text);
    }


}
