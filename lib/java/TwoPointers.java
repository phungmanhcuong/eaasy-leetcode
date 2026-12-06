/** Indexes {i, j}, i < j, with sorted[i] + sorted[j] == target, or null. */
final class TwoPointers {
    static int[] pairWithSum(int[] sorted, int target) {
        int i = 0;
        int j = sorted.length - 1;
        while (i < j) {
            long s = (long) sorted[i] + sorted[j];
            if (s == target) {
                return new int[] {i, j};
            }
            if (s < target) {
                i++; // need a bigger sum: only moving i can give one
            } else {
                j--;
            }
        }
        return null;
    }
}
