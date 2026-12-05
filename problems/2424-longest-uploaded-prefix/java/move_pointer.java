class LUPrefix {
    private final boolean[] uploaded;
    private int prefix = 0; // videos 1..prefix are all uploaded

    public LUPrefix(int n) {
        uploaded = new boolean[n + 2];
    }

    public void upload(int video) {
        uploaded[video] = true;
        while (uploaded[prefix + 1]) {
            prefix++; // each video is passed over once in total
        }
    }

    public int longest() {
        return prefix;
    }
}
