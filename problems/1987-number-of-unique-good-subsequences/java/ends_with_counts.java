class Solution {
    public int numberOfUniqueGoodSubsequences(String binary) {
        final long mod = 1_000_000_007;
        long endsWith0 = 0; // distinct subsequences starting with 1 and ending with 0
        long endsWith1 = 0; // ... ending with 1
        boolean hasZero = false;
        for (char c : binary.toCharArray()) {
            if (c == '0') {
                hasZero = true;
                endsWith0 = (endsWith0 + endsWith1) % mod; // append 0 to every one of them
            } else {
                endsWith1 = (endsWith0 + endsWith1 + 1) % mod; // append 1 to every one, or start "1"
            }
        }
        return (int) ((endsWith0 + endsWith1 + (hasZero ? 1 : 0)) % mod); // "0" itself counts once
    }
}
