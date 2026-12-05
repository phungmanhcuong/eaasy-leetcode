class Solution {
    public long removeZeros(long n) {
        long res = 0;
        for (char c : Long.toString(n).toCharArray()) {
            if (c != '0') {
                res = res * 10 + (c - '0'); // keep this digit
            }
        }
        return res;
    }
}
