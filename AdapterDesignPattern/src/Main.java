public class Main {
    public static void main(String[] args) {

        VideoPlayer videoPlayer = new VideoPlayer();
        videoPlayer.play("mp4", "Lord of the rings: The Two Towers.mp4");
        videoPlayer.play("webm", "Harry Potter and the Goblet of Fire.webm");
        videoPlayer.play("mov", "Harry Potter and the Deathly Hallows.mov");
    }
}