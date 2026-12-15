package level23.task13;

public class Main {
    static void method(MediaFile mediaFile){
        mediaFile.play();
    }

    public static void main(String[] args) {
        method(new AudioFile());
        method(new VideoFile());

    }
}
