class Solution {
    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> all = new HashSet<>();
        for (int x : nums) {
            all.add(x);
        }
        int need = all.size();
        Map<Integer, Integer> count = new HashMap<>();
        int total = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            count.merge(nums[right], 1, Integer::sum);
            while (count.size() == need) { // still complete without nums[left]?
                int c = count.merge(nums[left], -1, Integer::sum);
                if (c == 0) {
                    count.remove(nums[left]);
                }
                left++;
            }
            total += left; // starts 0..left-1 all give complete subarrays ending at right
        }
        return total;
    }
}
