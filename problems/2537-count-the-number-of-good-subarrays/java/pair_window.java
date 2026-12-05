class Solution {
    public long countGood(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        long pairs = 0; // equal pairs inside the window
        long good = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            int c = count.getOrDefault(nums[right], 0);
            pairs += c; // pairs with every copy already inside
            count.put(nums[right], c + 1);
            while (pairs >= k) { // shrink while it still has enough pairs
                int d = count.get(nums[left]) - 1;
                pairs -= d;
                count.put(nums[left], d);
                left++;
            }
            good += left; // starts 0..left-1 all give at least k pairs with this end
        }
        return good;
    }
}
