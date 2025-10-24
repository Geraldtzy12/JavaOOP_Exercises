import java.util.*;

class MusicLibrary {
    private List<String> songs = new ArrayList<>();
    public void addSong(String song) { songs.add(song); }
    public void removeSong(String song) { songs.remove(song); }
    public void playRandomSong() {
        if (songs.isEmpty()) System.out.println("No songs!");
        else System.out.println("Playing: " + songs.get(new Random().nextInt(songs.size())));
    }
}

public class MusicLibraryExample {
    public static void main(String[] args) {
        MusicLibrary lib = new MusicLibrary();
        lib.addSong("Song A");
        lib.addSong("Song B");
        lib.playRandomSong();
        lib.removeSong("Song A");
        lib.playRandomSong();
    }
}