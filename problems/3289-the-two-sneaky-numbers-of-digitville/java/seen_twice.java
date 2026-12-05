class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int[] res = new int[2];
        int k = 0;
        for (int x : nums) {
            if (!seen.add(x)) {
                res[k++] = x; // already seen: this one appears twice
            }
        }
        return res;
    }
}
