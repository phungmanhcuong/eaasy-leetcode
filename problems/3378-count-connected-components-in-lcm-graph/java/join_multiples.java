class Solution {
    private int[] parent;

    public int countComponents(int[] nums, int threshold) {
        parent = new int[threshold + 1];
        for (int i = 0; i <= threshold; i++) {
            parent[i] = i;
        }
        int alone = 0;
        for (int x : nums) {
            if (x > threshold) {
                alone++; // its lcm with anything is too big
                continue;
            }
            for (int v = 2 * x; v <= threshold; v += x) {
                union(x, v); // x and any other divisor of v are joined through v
            }
        }
        Set<Integer> roots = new HashSet<>();
        for (int x : nums) {
            if (x <= threshold) {
                roots.add(find(x));
            }
        }
        return roots.size() + alone;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
