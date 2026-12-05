class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        Set<String> seen = new HashSet<>();
        int pairs = 0;
        for (String w : words) {
            if (seen.contains(new StringBuilder(w).reverse().toString())) {
                pairs++; // its partner came earlier
            }
            seen.add(w);
        }
        return pairs;
    }
}
