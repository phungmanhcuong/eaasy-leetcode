class Solution {
    public int countPairs(List<Integer> nums, int target) {
        List<Integer> a = new ArrayList<>(nums);
        Collections.sort(a);
        int pairs = 0;
        int lo = 0;
        int hi = a.size() - 1;
        while (lo < hi) {
            if (a.get(lo) + a.get(hi) < target) {
                pairs += hi - lo; // a[lo] works with every number from lo + 1 to hi
                lo++;
            } else {
                hi--; // a[hi] is too big for anything left
            }
        }
        return pairs;
    }
}
