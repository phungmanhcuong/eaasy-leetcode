class Solution {
    public int minimumDeletions(String word, int k) {
        int[] freq = new int[26];
        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }
        int best = Integer.MAX_VALUE;
        for (int low : freq) { // the smallest count we keep
            if (low == 0) {
                continue;
            }
            int deletions = 0;
            for (int f : freq) {
                if (f < low) {
                    deletions += f; // too rare: delete it completely
                } else if (f > low + k) {
                    deletions += f - (low + k); // too common: cut it down
                }
            }
            best = Math.min(best, deletions);
        }
        return best;
    }
}
