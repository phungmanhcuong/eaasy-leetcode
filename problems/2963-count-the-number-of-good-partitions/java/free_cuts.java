class Solution {
    public int numberOfGoodPartitions(int[] nums) {
        Map<Integer, Integer> last = new HashMap<>(); // the last index of each value
        for (int i = 0; i < nums.length; i++) {
            last.put(nums[i], i);
        }
        long ways = 1;
        int reach = 0; // the current piece must go at least this far
        for (int i = 0; i < nums.length - 1; i++) {
            reach = Math.max(reach, last.get(nums[i]));
            if (reach == i) {
                ways = ways * 2 % 1_000_000_007; // a free cut after i: cut or not
            }
        }
        return (int) ways;
    }
}
