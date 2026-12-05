class Solution {
    public int[] findOriginalArray(int[] changed) {
        if (changed.length % 2 == 1) {
            return new int[0];
        }
        int[] a = changed.clone();
        Arrays.sort(a);
        Map<Integer, Integer> left = new HashMap<>(); // numbers not yet used
        for (int x : a) {
            left.merge(x, 1, Integer::sum);
        }
        int[] res = new int[a.length / 2];
        int k = 0;
        for (int x : a) {
            if (left.get(x) == 0) {
                continue; // already used as someone's double
            }
            left.merge(x, -1, Integer::sum); // x is an original: its double must exist
            if (left.getOrDefault(2 * x, 0) == 0) {
                return new int[0];
            }
            left.merge(2 * x, -1, Integer::sum);
            res[k++] = x;
        }
        return res;
    }
}
