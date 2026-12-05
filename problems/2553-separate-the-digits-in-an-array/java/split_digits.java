class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> out = new ArrayList<>();
        for (int x : nums) {
            for (char c : String.valueOf(x).toCharArray()) {
                out.add(c - '0'); // left to right
            }
        }
        int[] res = new int[out.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = out.get(i);
        }
        return res;
    }
}
