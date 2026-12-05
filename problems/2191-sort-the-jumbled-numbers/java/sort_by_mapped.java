class Solution {
    public int[] sortJumbled(int[] mapping, int[] nums) {
        int n = nums.length;
        long[][] keyed = new long[n][];
        for (int i = 0; i < n; i++) {
            keyed[i] = new long[] {mapped(mapping, nums[i]), i}; // the index keeps ties in order
        }
        Arrays.sort(keyed, (a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = nums[(int) keyed[i][1]];
        }
        return res;
    }

    private long mapped(int[] mapping, int x) {
        if (x == 0) {
            return mapping[0]; // 0 still has one digit
        }
        long value = 0;
        long place = 1;
        for (; x > 0; x /= 10, place *= 10) {
            value += mapping[x % 10] * place;
        }
        return value;
    }
}
