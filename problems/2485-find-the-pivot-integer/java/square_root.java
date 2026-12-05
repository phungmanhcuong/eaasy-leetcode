class Solution {
    public int pivotInteger(int n) {
        int total = n * (n + 1) / 2; // x^2 must equal this
        int x = (int) Math.sqrt(total);
        return x * x == total ? x : -1;
    }
}
