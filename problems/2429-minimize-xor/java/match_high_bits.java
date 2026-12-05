class Solution {
    public int minimizeXor(int num1, int num2) {
        int left = Integer.bitCount(num2); // 1-bits x must have
        int x = 0;
        for (int b = 30; b >= 0 && left > 0; b--) {
            if ((num1 >> b & 1) == 1) {
                x |= 1 << b; // cancel num1's biggest bits first
                left--;
            }
        }
        for (int b = 0; b <= 30 && left > 0; b++) {
            if ((x >> b & 1) == 0) {
                x |= 1 << b; // the rest go where they add the least
                left--;
            }
        }
        return x;
    }
}
