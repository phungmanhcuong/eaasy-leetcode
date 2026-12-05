class Solution {
    public long countPrefixSuffixPairs(String[] words) {
        List<Map<Integer, Integer>> next = new ArrayList<>(); // trie nodes: step -> child
        List<Integer> ends = new ArrayList<>(); // how many earlier words end at each node
        next.add(new HashMap<>());
        ends.add(0);
        long pairs = 0;
        for (String w : words) {
            int node = 0;
            int n = w.length();
            for (int i = 0; i < n; i++) {
                int step = (w.charAt(i) - 'a') * 26 + (w.charAt(n - 1 - i) - 'a'); // front letter, back letter
                Integer child = next.get(node).get(step);
                if (child == null) {
                    child = next.size();
                    next.get(node).put(step, child);
                    next.add(new HashMap<>());
                    ends.add(0);
                }
                node = child;
                pairs += ends.get(node); // an earlier word that is a prefix and a suffix of w
            }
            ends.set(node, ends.get(node) + 1);
        }
        return pairs;
    }
}
