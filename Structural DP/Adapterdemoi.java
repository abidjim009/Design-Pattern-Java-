// Target Interface
interface MusicSystem {
    void play(String songName);
}

// Old Music API (Adaptee 1)
class OLD_musicAPi {
    public void playSong(String songName) {
        System.out.println("Playing song (Old API): " + songName);
    }
}

// Audio file class (used by NextGen API)
class AudioFile {
    String name;

    public AudioFile(String name) {
        this.name = name;
    }
}

// New Music API (Adaptee 2)
class NextGenAudioApi {
    public void startAudio(AudioFile file, int bitrate, boolean enableSurround) {
        System.out.println(
                "Playing (NextGen API): " + file.name +
                        ", Bitrate: " + bitrate +
                        ", Surround: " + enableSurround
        );
    }
}

// Adapter for OLD_musicAPi
class OldMusicAdapter implements MusicSystem {

    private OLD_musicAPi oldMusicAPI;

    public OldMusicAdapter(OLD_musicAPi oldMusicAPI) {

        this.oldMusicAPI = oldMusicAPI;
    }

    @Override
    public void play(String songName) {

        oldMusicAPI.playSong(songName);
    }
}

// Adapter for NextGenAudioApi
class NextGenAdapter implements MusicSystem {

    private NextGenAudioApi nextGenAudioApi;

    public NextGenAdapter(NextGenAudioApi nextGenAudioApi) {
        this.nextGenAudioApi = nextGenAudioApi;
    }

    @Override
    public void play(String songName) {
        AudioFile file = new AudioFile(songName);
        nextGenAudioApi.startAudio(file, 320, true);
    }
}

// Main Class
public class Adapterdemoi {
    public static void main(String[] args) {

        MusicSystem oldPlayer =
                new OldMusicAdapter(new OLD_musicAPi());
        oldPlayer.play("Jim");

        MusicSystem newPlayer =
                new NextGenAdapter(new NextGenAudioApi());
        newPlayer.play("JJ");
    }
}

