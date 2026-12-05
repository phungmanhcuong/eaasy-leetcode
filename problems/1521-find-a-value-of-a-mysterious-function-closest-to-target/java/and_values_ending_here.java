class Solution {
    public int closestToTarget(int[] arr, int target) {
        Set<Integer> ending = new HashSet<>(); // AND values of subarrays ending at the current index
        int best = Integer.MAX_VALUE;
        for (int x : arr) {
            Set<Integer> next = new HashSet<>();
            next.add(x); // the subarray of just x
            for (int v : ending) {
                next.add(v & x); // extend each earlier subarray by x
            }
            for (int v : next) {
                best = Math.min(best, Math.abs(v - target));
            }
            ending = next;
        }
        return best;
    }
}
