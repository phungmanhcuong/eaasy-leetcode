class Solution {
    public int longestSubsequence(int[] arr, int difference) {
        Map<Integer, Integer> chain = new HashMap<>(); // value -> longest chain seen so far that ends with it
        int best = 0;
        for (int x : arr) {
            int length = chain.getOrDefault(x - difference, 0) + 1; // extend the chain of the required predecessor
            chain.put(x, length);
            best = Math.max(best, length);
        }
        return best;
    }
}
