class Solution {
    public boolean repeatedStringMatch(String a, String b, int x, int y) {
        long la = a.length();
        long lb = b.length();
        long total = la * x; // length of a repeated x times
        long need = lb * y; // length of b repeated y times
        long period = la / gcd(la, lb) * lb; // after this many letters both patterns repeat together
        long check = Math.min(need, period);
        for (int o = 0; o < la; o++) {
            if (o + need > total) {
                break; // does not fit from here on
            }
            boolean ok = true;
            for (long t = 0; t < check && ok; t++) {
                ok = b.charAt((int) (t % lb)) == a.charAt((int) ((o + t) % la));
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }

    private long gcd(long p, long q) {
        while (q != 0) {
            long r = p % q;
            p = q;
            q = r;
        }
        return p;
    }
}
