class Solution {
    private int[] parent;

    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] s : allowedSwaps) {
            parent[find(s[0])] = find(s[1]); // swaps chain together: any order within a group
        }
        Map<Integer, Map<Integer, Integer>> have = new HashMap<>(); // group -> value -> count in source
        for (int i = 0; i < n; i++) {
            have.computeIfAbsent(find(i), g -> new HashMap<>()).merge(source[i], 1, Integer::sum);
        }
        int mismatches = 0;
        for (int i = 0; i < n; i++) {
            Map<Integer, Integer> counts = have.get(find(i));
            int left = counts.getOrDefault(target[i], 0);
            if (left > 0) {
                counts.put(target[i], left - 1); // a matching value can be moved here
            } else {
                mismatches++;
            }
        }
        return mismatches;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
