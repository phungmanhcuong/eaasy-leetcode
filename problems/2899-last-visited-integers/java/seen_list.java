class Solution {
    public List<Integer> lastVisitedIntegers(int[] nums) {
        List<Integer> seen = new ArrayList<>(); // positive numbers, in the order seen
        List<Integer> res = new ArrayList<>();
        int run = 0; // how many -1 in a row so far
        for (int x : nums) {
            if (x == -1) {
                run++;
                res.add(run <= seen.size() ? seen.get(seen.size() - run) : -1); // look run places back
            } else {
                seen.add(x);
                run = 0;
            }
        }
        return res;
    }
}
