class Solution {
    private int[] parent;

    public int maxActivated(int[][] points) {
        int n = points.length;
        parent = new int[2 * n]; // one node per distinct x and per distinct y
        for (int i = 0; i < 2 * n; i++) {
            parent[i] = i;
        }
        Map<Integer, Integer> xs = new HashMap<>();
        Map<Integer, Integer> ys = new HashMap<>();
        for (int[] p : points) {
            int a = xs.computeIfAbsent(p[0], z -> xs.size());
            int b = n + ys.computeIfAbsent(p[1], z -> ys.size());
            parent[find(a)] = find(b); // same x or same y: same group
        }
        Map<Integer, Integer> size = new HashMap<>(); // group -> number of points
        for (int[] p : points) {
            size.merge(find(xs.get(p[0])), 1, Integer::sum);
        }
        int first = 0;
        int second = 0;
        for (int s : size.values()) {
            if (s > first) {
                second = first;
                first = s;
            } else if (s > second) {
                second = s;
            }
        }
        return first + second + 1; // the new point links the two largest groups
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
