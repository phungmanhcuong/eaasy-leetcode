class Solution {
    public int longestStrChain(String[] words) {
        String[] sorted = words.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a.length(), b.length()));
        Map<String, Integer> chain = new HashMap<>(); // word -> longest chain ending with it
        int best = 0;
        for (String word : sorted) {
            int longest = 1;
            for (int i = 0; i < word.length(); i++) {
                String shorter = word.substring(0, i) + word.substring(i + 1); // a possible predecessor
                longest = Math.max(longest, chain.getOrDefault(shorter, 0) + 1);
            }
            chain.put(word, longest);
            best = Math.max(best, longest);
        }
        return best;
    }
}
