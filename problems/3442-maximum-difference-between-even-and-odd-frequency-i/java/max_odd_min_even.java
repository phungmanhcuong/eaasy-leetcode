class Solution {
    public int maxDifference(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int maxOdd = 0;
        int minEven = Integer.MAX_VALUE;
        for (int c : count) {
            if (c % 2 == 1) {
                maxOdd = Math.max(maxOdd, c);
            } else if (c > 0) {
                minEven = Math.min(minEven, c);
            }
        }
        return maxOdd - minEven;
    }
}
