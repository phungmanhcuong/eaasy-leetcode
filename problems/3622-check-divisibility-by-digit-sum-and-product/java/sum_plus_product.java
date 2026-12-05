class Solution {
    public boolean checkDivisibility(int n) {
        int sum = 0;
        int product = 1;
        for (int x = n; x > 0; x /= 10) {
            sum += x % 10;
            product *= x % 10;
        }
        return n % (sum + product) == 0;
    }
}
