class Solution {
    public String largestPalindromic(String num) {
        int[] count = new int[10];
        for (char c : num.toCharArray()) {
            count[c - '0']++;
        }
        StringBuilder half = new StringBuilder();
        for (int d = 9; d >= 0; d--) {
            if (d == 0 && half.length() == 0) {
                break; // zeros cannot lead the number
            }
            for (int k = 0; k < count[d] / 2; k++) {
                half.append(d); // pairs go on both sides, biggest first
            }
            count[d] %= 2;
        }
        String middle = "";
        for (int d = 9; d >= 0; d--) {
            if (count[d] > 0) {
                middle = String.valueOf(d); // the biggest leftover digit sits in the centre
                break;
            }
        }
        String result = half + middle + new StringBuilder(half).reverse();
        return result.isEmpty() ? "0" : result;
    }
}
