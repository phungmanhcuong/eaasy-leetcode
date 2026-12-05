class Solution {
    public List<Long> mergeAdjacent(int[] nums) {
        List<Long> st = new ArrayList<>(); // no two equal neighbours inside
        for (int x : nums) {
            long v = x;
            while (!st.isEmpty() && st.get(st.size() - 1) == v) {
                v += st.remove(st.size() - 1); // the leftmost equal pair: merge it
            }
            st.add(v);
        }
        return st;
    }
}
