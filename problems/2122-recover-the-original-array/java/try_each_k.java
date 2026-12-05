class Solution {
    public int[] recoverArray(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        for (int j = 1; j < n; j++) {
            int gap = a[j] - a[0]; // a guess for 2k: the smallest number pairs with a[j]
            if (gap == 0 || gap % 2 == 1) {
                continue;
            }
            int[] res = pairUp(a, gap);
            if (res != null) {
                return res;
            }
        }
        return new int[0];
    }

    /** Pair every number x with x + gap, smallest first; null if impossible. */
    private int[] pairUp(int[] a, int gap) {
        Map<Integer, Integer> left = new HashMap<>();
        for (int x : a) {
            left.merge(x, 1, Integer::sum);
        }
        int[] res = new int[a.length / 2];
        int k = 0;
        for (int x : a) {
            if (left.get(x) == 0) {
                continue; // already used as someone's higher partner
            }
            left.merge(x, -1, Integer::sum); // x is the lowest unused: it must be an "original - k"
            if (left.getOrDefault(x + gap, 0) == 0) {
                return null;
            }
            left.merge(x + gap, -1, Integer::sum);
            res[k++] = x + gap / 2;
        }
        return res;
    }
}
