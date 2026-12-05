class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int n = tops.length;
        int[] onTop = new int[7];
        int[] onBottom = new int[7];
        int[] onBoth = new int[7]; // dominoes showing the value on both halves
        for (int i = 0; i < n; i++) {
            onTop[tops[i]]++;
            onBottom[bottoms[i]]++;
            if (tops[i] == bottoms[i]) {
                onBoth[tops[i]]++;
            }
        }
        for (int v = 1; v <= 6; v++) {
            if (onTop[v] + onBottom[v] - onBoth[v] == n) { // every domino carries v
                return n - Math.max(onTop[v], onBottom[v]); // complete the row that already has more of it
            }
        }
        return -1;
    }
}
