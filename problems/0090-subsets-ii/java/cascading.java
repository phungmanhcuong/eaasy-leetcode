class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        int newStart = 0; // where the subsets created in the previous step begin
        for (int i = 0; i < nums.length; i++) {
            // a repeated value may only extend the subsets that the previous copy created
            int from = (i > 0 && nums[i] == nums[i - 1]) ? newStart : 0;
            newStart = res.size();
            for (int k = from; k < newStart; k++) {
                List<Integer> with = new ArrayList<>(res.get(k));
                with.add(nums[i]);
                res.add(with);
            }
        }
        return res;
    }
}
