package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryAudio;

import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryAudio.decoder.AudioDecoder;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryAudio.player.AudioPlayer;
import scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.AbstractFactoryAudio.processor.AudioProcessor;

public abstract class AudioFactory {
    public abstract MediaFormat supportsFormat();
    // Abstract methods for creating different parts of an audio system
    public abstract AudioPlayer createAudioPlayer(int volume, double playbackRate);
    public abstract AudioDecoder createAudioDecoder(byte[] audioData);
    public abstract AudioProcessor createAudioProcessor(byte[] audioData);
}