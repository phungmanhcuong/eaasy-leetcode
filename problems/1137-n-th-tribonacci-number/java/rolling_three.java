class Solution {
    public int tribonacci(int n) {
        if (n == 0) {
            return 0;
        }
        int a = 0; // T(k - 2)
        int b = 1; // T(k - 1)
        int c = 1; // T(k)
        for (int k = 2; k < n; k++) {
            int next = a + b + c;
            a = b;
            b = c;
            c = next;
        }
        return c;
    }
}
