class MusicData {
    // Вложенный Enum с количеством струн
    public enum StringCount {
        GUITAR_STRINGS(6),
        PIANO_STRINGS(88);  // У пианино тоже есть струны!

        private final int count;

        StringCount(int count) {
            this.count = count;
        }

        public int getCount() {
            return count;
        }
    }
}