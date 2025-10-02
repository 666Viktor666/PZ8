class Piano implements Playable {
    @Override
    public void play(MusicData.StringCount stringCount) {
        System.out.println("Пианино играет на " + stringCount.getCount() + " струнах");
    }
}
