class Solution {
    public int generateKey(int num1, int num2, int num3) {
        int key = 0;
        int place = 1;
        for (int i = 0; i < 4; i++) { // the four positions from the right
            int d = Math.min(num1 / place % 10, Math.min(num2 / place % 10, num3 / place % 10));
            key += d * place;
            place *= 10;
        }
        return key;
    }
}
