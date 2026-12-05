class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int[] a = aliceSizes.clone();
        int[] b = bobSizes.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        int sumA = 0;
        int sumB = 0;
        for (int x : a) {
            sumA += x;
        }
        for (int y : b) {
            sumB += y;
        }
        int delta = (sumA - sumB) / 2;
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            int diff = a[i] - b[j];
            if (diff == delta) {
                return new int[] {a[i], b[j]};
            }
            if (diff < delta) {
                i++; // Alice's box is too small relative to Bob's
            } else {
                j++;
            }
        }
        return new int[0];
    }
}
