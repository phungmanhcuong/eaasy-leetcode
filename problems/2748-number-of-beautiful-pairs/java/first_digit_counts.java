class Solution {
    public int countBeautifulPairs(int[] nums) {
        int[] firstCount = new int[10]; // how many earlier numbers start with each digit
        int pairs = 0;
        for (int x : nums) {
            int last = x % 10;
            for (int d = 1; d <= 9; d++) {
                if (gcd(d, last) == 1) {
                    pairs += firstCount[d];
                }
            }
            int first = x;
            while (first >= 10) {
                first /= 10;
            }
            firstCount[first]++;
        }
        return pairs;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
