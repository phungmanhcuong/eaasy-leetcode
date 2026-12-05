class Solution {
    private int[] parent;

    public int numberOfComponents(int[][] properties, int k) {
        int n = properties.length;
        List<Set<Integer>> sets = new ArrayList<>();
        for (int[] row : properties) {
            Set<Integer> s = new HashSet<>();
            for (int x : row) {
                s.add(x); // different values only
            }
            sets.add(s);
        }
        parent = new int[n];
        int groups = n;
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int shared = 0;
                for (int x : sets.get(i)) {
                    if (sets.get(j).contains(x)) {
                        shared++;
                    }
                }
                if (shared >= k) {
                    int a = find(i);
                    int b = find(j);
                    if (a != b) {
                        parent[a] = b;
                        groups--; // two groups became one
                    }
                }
            }
        }
        return groups;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
