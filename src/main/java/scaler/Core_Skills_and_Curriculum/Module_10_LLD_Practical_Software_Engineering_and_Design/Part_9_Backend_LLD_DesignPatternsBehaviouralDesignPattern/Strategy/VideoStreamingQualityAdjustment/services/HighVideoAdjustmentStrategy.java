package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.services;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.QualityAdjustmentStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.Video;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.VideoCodec;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.VideoQuality;

public class HighVideoAdjustmentStrategy implements QualityAdjustmentStrategy {
    @Override
    public VideoQuality supportsType() {
        return VideoQuality.HIGH; // This strategy supports high-quality videos
    }

    @Override
    public Video adjust(Video video) {
        video.setCodec(VideoCodec.VP9); // Set the codec to VP9 for high-quality videos
        video.setBitrate(2000); // Set the bitrate to 2000 for high-quality videos
        return video;
    }
}