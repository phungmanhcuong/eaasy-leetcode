class Solution {
    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            if (n % 3 == 2) {
                return false; // this power of three would be needed twice
            }
            n /= 3;
        }
        return true;
    }
}
