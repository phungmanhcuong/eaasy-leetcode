class Solution {
    public int countDigits(int num) {
        int count = 0;
        for (int v = num; v > 0; v /= 10) {
            if (num % (v % 10) == 0) { // num has no zero digits
                count++;
            }
        }
        return count;
    }
}
