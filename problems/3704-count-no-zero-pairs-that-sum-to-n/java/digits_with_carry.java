class Solution {
    public long countNoZeroPairs(long n) {
        String s = Long.toString(n);
        int len = s.length();
        // ways[carry][aAlive][bAlive]; "alive" means the number still has digits at this place
        long[][][] ways = new long[2][2][2];
        ways[0][1][1] = 1; // both numbers have at least one digit
        for (int pos = 0; pos < len; pos++) {
            int target = s.charAt(len - 1 - pos) - '0';
            long[][][] next = new long[2][2][2];
            for (int c = 0; c < 2; c++) {
                for (int aa = 0; aa < 2; aa++) {
                    for (int ba = 0; ba < 2; ba++) {
                        long cur = ways[c][aa][ba];
                        if (cur == 0) {
                            continue;
                        }
                        for (int na = 0; na <= aa; na++) { // a may end here (only after its first digit)
                            if (pos == 0 && na == 0) {
                                continue;
                            }
                            for (int nb = 0; nb <= ba; nb++) {
                                if (pos == 0 && nb == 0) {
                                    continue;
                                }
                                for (int da = na == 1 ? 1 : 0; da <= (na == 1 ? 9 : 0); da++) {
                                    for (int db = nb == 1 ? 1 : 0; db <= (nb == 1 ? 9 : 0); db++) {
                                        int sum = da + db + c;
                                        if (sum % 10 == target) {
                                            next[sum / 10][na][nb] += cur;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ways = next;
        }
        long total = 0;
        for (int aa = 0; aa < 2; aa++) {
            for (int ba = 0; ba < 2; ba++) {
                total += ways[0][aa][ba]; // no carry left over
            }
        }
        return total;
    }
}
