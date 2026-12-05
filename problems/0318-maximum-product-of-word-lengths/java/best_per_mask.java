class Solution {
    public int maxProduct(String[] words) {
        Map<Integer, Integer> longest = new HashMap<>(); // letter set -> length of the longest word with that set
        for (String w : words) {
            int mask = 0;
            for (char c : w.toCharArray()) {
                mask |= 1 << (c - 'a');
            }
            longest.merge(mask, w.length(), Math::max);
        }
        int[] masks = new int[longest.size()];
        int[] lens = new int[longest.size()];
        int k = 0;
        for (Map.Entry<Integer, Integer> e : longest.entrySet()) {
            masks[k] = e.getKey();
            lens[k++] = e.getValue();
        }
        int best = 0;
        for (int i = 0; i < k; i++) {
            for (int j = i + 1; j < k; j++) {
                if ((masks[i] & masks[j]) == 0) {
                    best = Math.max(best, lens[i] * lens[j]);
                }
            }
        }
        return best;
    }
}
