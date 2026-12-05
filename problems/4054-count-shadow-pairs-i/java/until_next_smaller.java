class Solution {
    public long shadowPairs(int[] nums) {
        int n = nums.length;
        int[] nextSmaller = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            nextSmaller[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        Map<Integer, List<Integer>> where = new HashMap<>();
        for (int i = 0; i < n; i++) {
            where.computeIfAbsent(nums[i], z -> new ArrayList<>()).add(i);
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            int end = nextSmaller[i]; // partners j satisfy i < j < end
            List<Integer> same = where.get(nums[i]);
            int equal = lower(same, end) - lower(same, i + 1); // copies of nums[i] inside (i, end)
            total += (end - i - 1) - equal; // everything there is >= nums[i]; drop the equal ones
        }
        return total;
    }

    private int lower(List<Integer> a, int v) {
        int l = 0;
        int r = a.size();
        while (l < r) {
            int m = (l + r) / 2;
            if (a.get(m) < v) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }
}
