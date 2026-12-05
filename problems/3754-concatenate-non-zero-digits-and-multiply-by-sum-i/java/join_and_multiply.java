class Solution {
    public long sumAndMultiply(int n) {
        long x = 0;
        long sum = 0;
        for (char c : Integer.toString(n).toCharArray()) {
            if (c != '0') {
                x = x * 10 + (c - '0'); // join the non-zero digits
                sum += c - '0';
            }
        }
        return x * sum;
    }
}
