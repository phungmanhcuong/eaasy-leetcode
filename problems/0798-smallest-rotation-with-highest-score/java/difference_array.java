class Solution {
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int[] change = new int[n]; // change[k]: score(k) - score(k - 1), built from two contributions
        for (int i = 0; i < n; i++) {
            // rotating by k moves nums[i] to index (i - k) mod n; it stops scoring when that index drops
            // below nums[i], i.e. at k = i - nums[i] + 1 (mod n)
            change[((i - nums[i] + 1) % n + n) % n]--;
        }
        int best = 0;
        int score = change[0]; // scores are compared relative to a common offset
        int bestScore = score;
        for (int k = 1; k < n; k++) {
            // every rotation step also moves one element from index 0 to index n - 1, where it always scores
            score += change[k] + 1;
            if (score > bestScore) { // strict: the smallest k among the best
                bestScore = score;
                best = k;
            }
        }
        return best;
    }
}
