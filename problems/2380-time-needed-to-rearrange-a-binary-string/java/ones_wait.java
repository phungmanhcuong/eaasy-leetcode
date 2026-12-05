class Solution {
    public int secondsToRemoveOccurrences(String s) {
        int zeros = 0;
        int time = 0; // when the latest 1 reaches its final place
        for (char c : s.toCharArray()) {
            if (c == '0') {
                zeros++;
            } else if (zeros > 0) {
                time = Math.max(time + 1, zeros); // it needs `zeros` moves, and waits for the 1 ahead
            }
        }
        return time;
    }
}
