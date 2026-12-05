class Solution {
    public int[] resultArray(int[] nums) {
        List<Integer> a = new ArrayList<>(List.of(nums[0]));
        List<Integer> b = new ArrayList<>(List.of(nums[1]));
        for (int i = 2; i < nums.length; i++) {
            if (a.get(a.size() - 1) > b.get(b.size() - 1)) {
                a.add(nums[i]);
            } else {
                b.add(nums[i]);
            }
        }
        int[] res = new int[nums.length];
        int k = 0;
        for (int x : a) {
            res[k++] = x;
        }
        for (int x : b) {
            res[k++] = x;
        }
        return res;
    }
}
