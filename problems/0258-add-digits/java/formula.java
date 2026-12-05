class Solution {
    public int addDigits(int num) {
        return num == 0 ? 0 : 1 + (num - 1) % 9; // shift to 0..8, take the remainder, shift back to 1..9
    }
}
