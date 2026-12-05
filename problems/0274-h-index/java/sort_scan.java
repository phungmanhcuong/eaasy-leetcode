class Solution {
    public int hIndex(int[] citations) {
        int[] sorted = citations.clone();
        Arrays.sort(sorted); // ascending
        int n = sorted.length;
        int h = 0;
        // read from the largest: the paper of rank h + 1 must have at least h + 1 citations
        while (h < n && sorted[n - 1 - h] >= h + 1) {
            h++;
        }
        return h;
    }
}
