class Solution {
    public long minimumCost(String s, String t, int flipCost, int swapCost, int crossCost) {
        long a = 0; // positions with s = 0, t = 1
        long b = 0; // positions with s = 1, t = 0
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != t.charAt(i)) {
                if (s.charAt(i) == '0') {
                    a++;
                } else {
                    b++;
                }
            }
        }
        long f = flipCost;
        long pairs = Math.min(a, b);
        long cost = pairs * Math.min(swapCost, 2 * f); // an A and a B fix each other with one swap
        long left = Math.abs(a - b); // the same type is left over
        cost += (left / 2) * Math.min(2 * f, (long) crossCost + swapCost); // cross one, then swap
        cost += (left % 2) * f; // the last one is flipped
        return cost;
    }
}
