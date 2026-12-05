class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; // positions where both have a 1 produce a carry into the next position
            a = a ^ b; // the sum bit by bit, ignoring carries
            b = carry; // add the carries in the next round
        }
        return a;
    }
}
