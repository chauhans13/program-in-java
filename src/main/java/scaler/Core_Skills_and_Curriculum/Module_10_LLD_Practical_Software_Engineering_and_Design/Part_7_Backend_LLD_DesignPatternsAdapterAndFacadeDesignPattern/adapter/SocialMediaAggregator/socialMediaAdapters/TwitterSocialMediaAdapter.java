package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.socialMediaAdapters;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.SocialMediaAdapter;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.SocialMediaPost;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.external.TwitterApi;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_7_Backend_LLD_DesignPatternsAdapterAndFacadeDesignPattern.adapter.SocialMediaAggregator.external.TwitterTweet;

import java.util.ArrayList;
import java.util.List;

public  class TwitterSocialMediaAdapter implements SocialMediaAdapter {
    private TwitterApi twitterApi = new TwitterApi();

    @Override
    public List<SocialMediaPost> getPosts(Long id, Long timestamp) {
        // TODO Auto-generated method stub
        List<TwitterTweet> tweets = twitterApi.getTweets(id);
        return convertToSocialMediaPost(tweets);
    }

    private List<SocialMediaPost> convertToSocialMediaPost(List<TwitterTweet> tweets) {
        List<SocialMediaPost> posts = new ArrayList<>();
        for(TwitterTweet tweet: tweets){
            SocialMediaPost post = new SocialMediaPost(tweet.getId(), tweet.getTweet(),tweet.getUserId(), null);
            posts.add(post);
        }
        return posts;
    }

    @Override
    public void postStatus(Long userId, String text) {
        // TODO Auto-generated method stub
        twitterApi.tweet(userId, text);
    }

}
