class Solution {
    public boolean completePrime(int num) {
        String s = Integer.toString(num);
        for (int i = 1; i <= s.length(); i++) {
            if (!isPrime(Long.parseLong(s.substring(0, i))) || !isPrime(Long.parseLong(s.substring(s.length() - i)))) {
                return false; // a prefix or a suffix is not prime
            }
        }
        return true;
    }

    private boolean isPrime(long v) {
        if (v < 2) {
            return false;
        }
        for (long d = 2; d * d <= v; d++) {
            if (v % d == 0) {
                return false;
            }
        }
        return true;
    }
}
