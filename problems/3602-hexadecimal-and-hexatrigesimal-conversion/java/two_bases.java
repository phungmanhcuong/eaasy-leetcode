class Solution {
    public String concatHex36(int n) {
        long sq = (long) n * n;
        long cube = sq * n;
        return inBase(sq, 16) + inBase(cube, 36);
    }

    private String inBase(long x, int base) {
        String digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        while (x > 0) {
            sb.append(digits.charAt((int) (x % base))); // lowest digit first
            x /= base;
        }
        return sb.reverse().toString();
    }
}
