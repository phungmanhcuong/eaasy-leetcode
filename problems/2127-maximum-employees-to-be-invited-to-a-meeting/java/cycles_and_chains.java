class Solution {
    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        int[] indegree = new int[n];
        for (int f : favorite) {
            indegree[f]++;
        }
        int[] chain = new int[n]; // the longest chain of people leading into each person
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) { // peel off everyone not on a cycle
            int v = queue.poll();
            int f = favorite[v];
            chain[f] = Math.max(chain[f], chain[v] + 1);
            if (--indegree[f] == 0) {
                queue.add(f);
            }
        }
        int biggestCycle = 0;
        int pairsWithChains = 0;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                continue; // not on a cycle, or its cycle was already counted
            }
            int length = 0;
            for (int v = i; indegree[v] != 0; v = favorite[v]) {
                indegree[v] = 0; // mark the cycle as visited
                length++;
            }
            if (length == 2) { // two people who like each other: chains can attach on both sides
                pairsWithChains += 2 + chain[i] + chain[favorite[i]];
            } else {
                biggestCycle = Math.max(biggestCycle, length);
            }
        }
        return Math.max(biggestCycle, pairsWithChains); // all pairs can share one table
    }
}
