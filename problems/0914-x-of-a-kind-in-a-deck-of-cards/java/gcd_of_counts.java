class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int card : deck) {
            count.merge(card, 1, Integer::sum);
        }
        int g = 0; // gcd(0, c) = c
        for (int c : count.values()) {
            g = gcd(g, c);
        }
        return g >= 2; // any divisor >= 2 of the gcd is a valid group size
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
