class Solution {
    public int findLongestChain(int[][] pairs) {
        int[][] sorted = pairs.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1])); // smallest second number first
        int length = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int[] p : sorted) {
            if (p[0] > lastEnd) { // strictly after the last pair of the chain
                length++;
                lastEnd = p[1];
            }
        }
        return length;
    }
}
