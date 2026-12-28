package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.services;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.QualityAdjustmentStrategy;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.Video;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.VideoCodec;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Strategy.VideoStreamingQualityAdjustment.VideoQuality;

public class LowVideoAdjustmentStrategy implements QualityAdjustmentStrategy {
    @Override
    public VideoQuality supportsType() {
        return VideoQuality.LOW; // This strategy supports low-quality videos
    }

    @Override
    public Video adjust(Video video) {
        video.setCodec(VideoCodec.H264); // Set the codec to H264 for low-quality videos
        video.setBitrate(500); // Set the bitrate to 500 for low-quality videos
        return video;
    }
}