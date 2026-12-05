class Solution {
    public int minTimeToType(String word) {
        int time = 0;
        char at = 'a';
        for (char c : word.toCharArray()) {
            int d = Math.abs(c - at);
            time += Math.min(d, 26 - d) + 1; // the shorter way round, then type
            at = c;
        }
        return time;
    }
}
