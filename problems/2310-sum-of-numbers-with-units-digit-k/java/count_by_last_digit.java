class Solution {
    public int minimumNumbers(int num, int k) {
        if (num == 0) {
            return 0; // the empty set adds up to 0
        }
        for (int c = 1; c <= 10; c++) { // last digits of c * k repeat after 10 steps
            if (c * k <= num && (num - c * k) % 10 == 0) {
                return c; // c numbers ending in k; the rest is added in tens
            }
        }
        return -1;
    }
}
