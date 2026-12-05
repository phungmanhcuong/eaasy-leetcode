class Solution {
    public int fib(int n) {
        int a = 0; // F(i)
        int b = 1; // F(i + 1)
        for (int i = 0; i < n; i++) {
            int next = a + b;
            a = b;
            b = next;
        }
        return a;
    }
}
