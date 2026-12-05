class Solution {
    public long countDistinct(long n) {
        String s = Long.toString(n);
        int len = s.length();
        long count = 0;
        long pow = 1;
        for (int l = 1; l < len; l++) {
            pow *= 9;
            count += pow; // every zero-free number with fewer digits
        }
        long rest = 1;
        for (int i = 0; i < len - 1; i++) {
            rest *= 9;
        }
        for (int i = 0; i < len; i++) { // same length: go digit by digit
            int d = s.charAt(i) - '0';
            if (d == 0) {
                return count; // n itself and everything after this prefix has a zero
            }
            count += (d - 1) * rest; // a smaller non-zero digit here, anything zero-free after
            rest /= 9;
        }
        return count + 1; // n itself is zero-free
    }
}
