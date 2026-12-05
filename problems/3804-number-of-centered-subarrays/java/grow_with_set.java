class Solution {
    public int centeredSubarrays(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            Set<Long> values = new HashSet<>();
            long sum = 0;
            for (int j = i; j < nums.length; j++) {
                values.add((long) nums[j]);
                sum += nums[j];
                if (values.contains(sum)) { // the sum equals one of its numbers
                    count++;
                }
            }
        }
        return count;
    }
}
