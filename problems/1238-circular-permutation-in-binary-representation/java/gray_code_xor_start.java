class Solution {
    public List<Integer> circularPermutation(int n, int start) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < (1 << n); i++) {
            // the Gray code sequence starts at 0; XOR with start moves it to start, keeping one-bit steps
            res.add((i ^ (i >> 1)) ^ start);
        }
        return res;
    }
}
