class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> res = new ArrayList<>(1 << n);
        for (int i = 0; i < (1 << n); i++) {
            res.add(i ^ (i >> 1)); // the i-th word of the reflected binary Gray code
        }
        return res;
    }
}
