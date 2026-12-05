class Solution {
    private int[] parent;

    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        parent[firstPerson] = 0; // person 0's group = people who know the secret
        int[][] ms = meetings.clone();
        Arrays.sort(ms, (a, b) -> a[2] - b[2]);
        for (int i = 0; i < ms.length; ) {
            int j = i;
            while (j < ms.length && ms[j][2] == ms[i][2]) { // all meetings at this time
                union(ms[j][0], ms[j][1]);
                j++;
            }
            for (int k = i; k < j; k++) { // the secret did not reach these people at this time: undo
                for (int p : new int[] {ms[k][0], ms[k][1]}) {
                    if (find(p) != find(0)) {
                        parent[p] = p;
                    }
                }
            }
            i = j;
        }
        List<Integer> res = new ArrayList<>();
        for (int p = 0; p < n; p++) {
            if (find(p) == find(0)) {
                res.add(p);
            }
        }
        return res;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) {
            return;
        }
        if (rb == find(0)) { // keep person 0's group root fixed
            parent[ra] = rb;
        } else {
            parent[rb] = ra;
        }
    }
}
