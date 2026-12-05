class Solution {
    public int similarPairs(String[] words) {
        Map<Integer, Integer> seen = new HashMap<>(); // letter set -> words so far with it
        int pairs = 0;
        for (String w : words) {
            int mask = 0;
            for (char c : w.toCharArray()) {
                mask |= 1 << (c - 'a');
            }
            pairs += seen.getOrDefault(mask, 0); // pairs with every earlier word using the same letters
            seen.merge(mask, 1, Integer::sum);
        }
        return pairs;
    }
}
