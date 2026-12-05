class Solution {
    private int[] parent;

    public long maxAlternatingSum(int[] nums, int[][] swaps) {
        int n = nums.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] s : swaps) {
            parent[find(s[0])] = find(s[1]);
        }
        Map<Integer, List<Integer>> groups = new HashMap<>(); // root -> positions
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), z -> new ArrayList<>()).add(i);
        }
        long total = 0;
        for (List<Integer> pos : groups.values()) {
            int evens = 0;
            List<Integer> vals = new ArrayList<>();
            for (int i : pos) {
                vals.add(nums[i]);
                if (i % 2 == 0) {
                    evens++;
                }
            }
            vals.sort(Collections.reverseOrder());
            for (int t = 0; t < vals.size(); t++) {
                total += t < evens ? vals.get(t) : -vals.get(t); // largest values on the added spots
            }
        }
        return total;
    }

    private int find(int v) {
        while (parent[v] != v) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }
}
