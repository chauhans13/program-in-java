package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.services;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.QualityAdjustmentStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.Video;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.VideoCodec;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.VideoQuality;

public class MediumVideoAdjustmentStrategy implements QualityAdjustmentStrategy {
    @Override
    public VideoQuality supportsType() {
        return VideoQuality.MEDIUM; // This strategy supports medium-quality videos
    }

    @Override
    public Video adjust(Video video) {
        video.setCodec(VideoCodec.H265); // Set the codec to H265 for medium-quality videos
        video.setBitrate(1000); // Set the bitrate to 1000 for medium-quality videos
        return video;
    }
}
