class Solution {
    public String subStrHash(String s, int power, int modulo, int k, int hashValue) {
        int n = s.length();
        long p = power % modulo;
        long pk = 1; // power^k mod modulo: the weight of the letter that drops off
        for (int i = 0; i < k; i++) {
            pk = pk * p % modulo;
        }
        long hash = 0;
        int best = 0;
        for (int i = n - 1; i >= 0; i--) { // slide the window leftwards
            hash = (hash * p + (s.charAt(i) - 'a' + 1)) % modulo; // the new first letter gets power^0
            if (i + k < n) {
                hash = ((hash - (s.charAt(i + k) - 'a' + 1) * pk) % modulo + modulo) % modulo;
            }
            if (i + k <= n && hash == hashValue) {
                best = i; // scanning leftwards, the last match is the leftmost one
            }
        }
        return s.substring(best, best + k);
    }
}
