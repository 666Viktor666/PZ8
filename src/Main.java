public class Main {
    public static void main(String[] args) {
        Playable guitar = new Guitar();
        Playable piano = new Piano();

        guitar.play(MusicData.StringCount.GUITAR_STRINGS);
        piano.play(MusicData.StringCount.PIANO_STRINGS);
    }
}