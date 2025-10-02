class Guitar implements Playable {
    @Override
    public void play(MusicData.StringCount stringCount) {
        System.out.println("Гитара играет на " + stringCount.getCount() + " струнах");
    }
}