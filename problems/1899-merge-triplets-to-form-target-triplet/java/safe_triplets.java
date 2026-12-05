class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] reached = new boolean[3];
        for (int[] t : triplets) {
            if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) {
                continue; // merging it would overshoot forever: never use it
            }
            for (int i = 0; i < 3; i++) {
                if (t[i] == target[i]) {
                    reached[i] = true;
                }
            }
        }
        return reached[0] && reached[1] && reached[2];
    }
}
