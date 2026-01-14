public class MediaAdapter implements MediaPlayer{

    private VLCPlayer vlcPlayer;
    private WindowsMediaPlayer windowsMediaPlayer;

    public MediaAdapter(String audioType){
        if (audioType.equals("mp4")){
            windowsMediaPlayer = new WindowsMediaPlayer();
        } else if (audioType.equals("webm")){
            vlcPlayer = new VLCPlayer();
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equals("mp4")){
            windowsMediaPlayer.playMediaPlayer(fileName);
        } else if (audioType.equals("webm")){
            vlcPlayer.playVLCPlayer(fileName);
        }
    }
}
