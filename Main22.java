interface MediaPlayer{
    void play();
    void pause();
    void stop();
}
class AudioPlayer implements MediaPlayer{
    String status="Stopped";
    @Override
    public void play(){
        status="Playing";
        System.out.println("Audio Playing");
    }
    @Override
    public void pause(){
        status="Paused";
        System.out.println("Audio Paused");
    }
    @Override
    public void stop(){
        status="Stopped";
        System.out.println("Audio Stopped");
    }
}
class VideoPlayer implements MediaPlayer{
    String status="Stopped";
    @Override
    public void play(){
        status="Playing";
        System.out.println("Video Playing");
    }
    @Override
    public void pause(){
        status="Paused";
        System.out.println("Video Paused");
    }
    @Override
    public void stop(){
        status="Stopped";
        System.out.println("Video Stopped");
    }
}
class OnlineStreamingPlayer implements MediaPlayer{
    String status="Stopped";
    @Override
    public void play(){
        status="Playing";
        System.out.println("Online Streaming Started");
    }
    @Override
    public void pause(){
        status="Paused";
        System.out.println("Online Streaming Paused");
    }
    @Override
    public void stop(){
        status="Stopped";
        System.out.println("Online Streaming Stopped");
    }
}
public class Main22{
    public static void main(String[] args){
        MediaPlayer m=new AudioPlayer();
        m.play();
        m.pause();
        m.stop();

        m=new VideoPlayer();
        m.play();
        m.pause();
        m.stop();

        m=new OnlineStreamingPlayer();
        m.play();
        m.pause();
        m.stop();
    }
}