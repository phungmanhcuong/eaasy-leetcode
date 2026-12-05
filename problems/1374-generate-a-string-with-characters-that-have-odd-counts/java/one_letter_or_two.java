class Solution {
    public String generateTheString(int n) {
        if (n % 2 == 1) {
            return "a".repeat(n); // an odd count of one letter
        }
        return "a".repeat(n - 1) + "b"; // n - 1 is odd, and 1 is odd
    }
}
