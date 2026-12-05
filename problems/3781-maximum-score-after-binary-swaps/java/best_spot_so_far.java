class Solution {
    public long maximumScore(int[] nums, String s) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder()); // positions reached so far
        long score = 0;
        for (int i = 0; i < nums.length; i++) {
            heap.add(nums[i]);
            if (s.charAt(i) == '1') {
                score += heap.poll(); // this '1' settles on the best free spot so far
            }
        }
        return score;
    }
}
