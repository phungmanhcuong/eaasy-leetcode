class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int minSoFar = arrays.get(0).get(0); // smallest first element among the earlier arrays
        int maxSoFar = arrays.get(0).get(arrays.get(0).size() - 1); // largest last element among them
        int best = 0;
        for (int i = 1; i < arrays.size(); i++) {
            List<Integer> a = arrays.get(i);
            int first = a.get(0);
            int last = a.get(a.size() - 1);
            // pair this array with an EARLIER one: the two numbers always come from different arrays
            best = Math.max(best, Math.max(last - minSoFar, maxSoFar - first));
            minSoFar = Math.min(minSoFar, first);
            maxSoFar = Math.max(maxSoFar, last);
        }
        return best;
    }
}
