class Solution {
    public int edgeScore(int[] edges) {
        long[] score = new long[edges.length]; // sums can pass 32 bits
        for (int i = 0; i < edges.length; i++) {
            score[edges[i]] += i;
        }
        int best = 0;
        for (int v = 1; v < edges.length; v++) {
            if (score[v] > score[best]) {
                best = v; // strictly greater: ties keep the smaller index
            }
        }
        return best;
    }
}
