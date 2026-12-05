class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        // weak[i].get(d): number of subsequences of length >= 2 that end at index i with common difference d
        List<Map<Long, Integer>> weak = new ArrayList<>();
        int total = 0;
        for (int i = 0; i < n; i++) {
            Map<Long, Integer> here = new HashMap<>();
            for (int j = 0; j < i; j++) {
                long d = (long) nums[i] - nums[j]; // long: the difference can overflow an int
                int endingAtJ = weak.get(j).getOrDefault(d, 0);
                // each of those has length >= 2; with nums[i] appended it has length >= 3: a real answer
                total += endingAtJ;
                // new weak sequences ending at i: all of those extended, plus the pair (j, i) itself
                here.merge(d, endingAtJ + 1, Integer::sum);
            }
            weak.add(here);
        }
        return total;
    }
}
