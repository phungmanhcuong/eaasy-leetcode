class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum = 0;
        for (int v = x; v > 0; v /= 10) {
            sum += v % 10;
        }
        return x % sum == 0 ? sum : -1;
    }
}
