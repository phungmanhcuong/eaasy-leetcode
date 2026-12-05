class Solution {
    public int findNthDigit(int n) {
        int remaining = n;
        for (int number = 1; ; number++) {
            String text = Integer.toString(number);
            if (remaining <= text.length()) {
                return text.charAt(remaining - 1) - '0';
            }
            remaining -= text.length(); // this number is used up
        }
    }
}
