class Solution {
    public long maximumSubsequenceCount(String text, String pattern) {
        char a = pattern.charAt(0);
        char b = pattern.charAt(1);
        long pairs = 0;
        long countA = 0;
        long countB = 0;
        for (char c : text.toCharArray()) {
            if (c == b) {
                pairs += countA; // pairs with every earlier a (checked before counting c as an a)
                countB++;
            }
            if (c == a) {
                countA++;
            }
        }
        return pairs + Math.max(countA, countB); // a at the front pairs with every b; b at the end with every a
    }
}
