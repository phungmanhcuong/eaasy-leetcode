class Solution {
    public int bitwiseComplement(int n) {
        int mask = 1; // ones over the whole length of n; zero has one digit
        while (mask < n) {
            mask = mask << 1 | 1;
        }
        return n ^ mask;
    }
}
