class Solution {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> res = new ArrayList<>();
        int remainder = 0; // value of the prefix modulo 5
        for (int bit : nums) {
            remainder = (remainder * 2 + bit) % 5; // the full value would overflow after 64 bits
            res.add(remainder == 0);
        }
        return res;
    }
}
