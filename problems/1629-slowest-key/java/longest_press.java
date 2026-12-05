class Solution {
    public char slowestKey(int[] releaseTimes, String keysPressed) {
        char best = keysPressed.charAt(0);
        int longest = releaseTimes[0];
        for (int i = 1; i < releaseTimes.length; i++) {
            int d = releaseTimes[i] - releaseTimes[i - 1]; // this key was held since the previous release
            char c = keysPressed.charAt(i);
            if (d > longest || (d == longest && c > best)) {
                longest = d;
                best = c;
            }
        }
        return best;
    }
}
