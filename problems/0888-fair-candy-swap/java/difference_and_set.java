class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0;
        int sumB = 0;
        for (int x : aliceSizes) {
            sumA += x;
        }
        Set<Integer> bob = new HashSet<>();
        for (int y : bobSizes) {
            sumB += y;
            bob.add(y);
        }
        int delta = (sumA - sumB) / 2; // Alice must give a box that is larger than the one she receives by this much
        for (int x : aliceSizes) {
            if (bob.contains(x - delta)) {
                return new int[] {x, x - delta};
            }
        }
        return new int[0];
    }
}
