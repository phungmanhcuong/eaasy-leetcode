class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> res = new ArrayList<>(1 << n);
        res.add(0); // the code for 0 bits
        for (int bit = 0; bit < n; bit++) {
            // append the sequence so far in reverse order, with the new highest bit set
            for (int i = res.size() - 1; i >= 0; i--) {
                res.add(res.get(i) | (1 << bit));
            }
        }
        return res;
    }
}
