class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        for (int mask = 0; mask < (1 << 9); mask++) { // bit i set: the digit i + 1 is used
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            int sum = 0;
            List<Integer> digits = new ArrayList<>();
            for (int i = 0; i < 9; i++) {
                if ((mask >> i & 1) == 1) {
                    sum += i + 1;
                    digits.add(i + 1);
                }
            }
            if (sum == n) {
                res.add(digits);
            }
        }
        return res;
    }
}
