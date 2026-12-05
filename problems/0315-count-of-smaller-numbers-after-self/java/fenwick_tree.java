class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int offset = 10001; // values lie in [-10^4, 10^4]: shift them to 1..20001
        int size = 20002;
        int[] tree = new int[size + 1]; // counts of the values seen so far (those to the right)
        Integer[] res = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int v = nums[i] + offset;
            int smaller = 0;
            for (int x = v - 1; x > 0; x -= x & -x) { // how many seen values are <= v - 1
                smaller += tree[x];
            }
            res[i] = smaller;
            for (int x = v; x <= size; x += x & -x) { // record this value
                tree[x]++;
            }
        }
        return Arrays.asList(res);
    }
}
