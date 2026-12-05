class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count = 0;
        for (int x = low; x <= high; x++) {
            String s = String.valueOf(x);
            int n = s.length();
            if (n % 2 != 0) {
                continue; // an odd number of digits is never symmetric
            }
            int diff = 0;
            for (int i = 0; i < n; i++) {
                diff += (i < n / 2 ? 1 : -1) * (s.charAt(i) - '0'); // first half minus second half
            }
            if (diff == 0) {
                count++;
            }
        }
        return count;
    }
}
