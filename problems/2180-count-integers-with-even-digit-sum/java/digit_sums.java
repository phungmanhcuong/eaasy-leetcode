class Solution {
    public int countEven(int num) {
        int count = 0;
        for (int x = 1; x <= num; x++) {
            int sum = 0;
            for (int v = x; v > 0; v /= 10) {
                sum += v % 10;
            }
            if (sum % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
