class Solution {
    public long countPalindromePaths(List<Integer> parent, String s) {
        int n = parent.size();
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent.get(i)).add(i);
        }
        int[] mask = new int[n]; // letter parities on the path from the root
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        Map<Integer, Integer> seen = new HashMap<>();
        long pairs = 0;
        while (!stack.isEmpty()) {
            int v = stack.pop();
            int m = mask[v];
            pairs += seen.getOrDefault(m, 0); // same parities: every letter count is even
            for (int b = 0; b < 26; b++) {
                pairs += seen.getOrDefault(m ^ (1 << b), 0); // exactly one odd letter
            }
            seen.merge(m, 1, Integer::sum);
            for (int c : children.get(v)) {
                mask[c] = m ^ (1 << (s.charAt(c) - 'a')); // the edge to c carries letter s[c]
                stack.push(c);
            }
        }
        return pairs;
    }
}
