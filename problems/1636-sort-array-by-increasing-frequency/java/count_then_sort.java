class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        Integer[] boxed = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            boxed[i] = nums[i];
        }
        // rarer first; equally common: the larger value first
        Arrays.sort(boxed, (a, b) -> !count.get(a).equals(count.get(b)) ? count.get(a) - count.get(b) : b - a);
        int[] res = new int[nums.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = boxed[i];
        }
        return res;
    }
}
