class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : target) {
            count.merge(x, 1, Integer::sum);
        }
        for (int x : arr) {
            if (count.merge(x, -1, Integer::sum) < 0) {
                return false; // arr has more copies of x than target
            }
        }
        return true; // same length, and no number is used too often
    }
}
