package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryAudio;

public class AudioPlayerFactory {

    public static AudioPlayer createAudioPlayer(MediaFormat mediaFormat, int volume, double playBackRate){
        return switch (mediaFormat){
            case MP3 -> new MP3Player(volume,playBackRate);
            case WAV -> new WAVPlayer(volume,playBackRate);
            case FLAC -> new FLACPlayer(volume,playBackRate);
            default -> throw new IllegalArgumentException("Unsupported provided audio Format "+ mediaFormat);
        };
    }
}

