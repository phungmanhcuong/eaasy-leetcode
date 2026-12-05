class Solution {
    public int findComplement(int num) {
        int mask = 1;
        while (mask < num) {
            mask = mask << 1 | 1; // 1, 11, 111, ... until it covers every bit of num
        }
        return num ^ mask; // XOR with 1 flips a bit; the leading zeros are left alone
    }
}
