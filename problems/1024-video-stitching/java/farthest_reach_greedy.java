class Solution {
    public int videoStitching(int[][] clips, int time) {
        int[] reach = new int[time + 1]; // reach[s]: farthest end among the clips that start at s
        for (int[] clip : clips) {
            if (clip[0] <= time) {
                reach[clip[0]] = Math.max(reach[clip[0]], clip[1]);
            }
        }
        int count = 0;
        int currentEnd = 0; // the clips chosen so far cover [0, currentEnd]
        int farthest = 0; // best end reachable with one more clip starting inside the covered part
        for (int t = 0; t < time; t++) {
            farthest = Math.max(farthest, reach[t]);
            if (farthest <= t) {
                return -1; // no clip covers the moment after t
            }
            if (t == currentEnd) {
                count++; // the current clip ends here: switch to the one reaching farthest
                currentEnd = farthest;
            }
        }
        return count;
    }
}
