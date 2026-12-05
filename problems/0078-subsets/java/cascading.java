class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>()); // the subsets of nothing: just the empty set
        for (int x : nums) {
            int size = res.size();
            for (int i = 0; i < size; i++) { // every subset so far, once more with x added
                List<Integer> with = new ArrayList<>(res.get(i));
                with.add(x);
                res.add(with);
            }
        }
        return res;
    }
}
