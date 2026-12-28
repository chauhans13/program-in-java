package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryAudio;

public abstract class AudioPlayer {
    private int volume;
    private double playBackRate;
    public abstract MediaFormat supportsType();
    public abstract void play();
    public abstract void pause();
    public abstract void stop();
    public AudioPlayer(int volume, double playBackRate){
        this.volume = volume;
        this.playBackRate = playBackRate;
    }
    // Method for setting the volume of the AudioPlayer
    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
            System.out.println("Volume set to " + volume);
        } else {
            System.out.println("Invalid volume level");
        }
    }
    public double getPlayBackRate() {
        return playBackRate;
    }
    public int getVolume() {
        return volume;
    }
}
