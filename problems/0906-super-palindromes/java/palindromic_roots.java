class Solution {
    public int superpalindromesInRange(String left, String right) {
        long lo = Long.parseLong(left);
        long hi = Long.parseLong(right);
        int count = 0;
        // the root has at most 9 digits: build it from a left half of at most 5 digits
        for (int half = 1; half < 100_000; half++) {
            String h = Integer.toString(half);
            String reversed = new StringBuilder(h).reverse().toString();
            // odd length (the last digit of the half is the middle) and even length
            for (String rootText : new String[] {h + reversed.substring(1), h + reversed}) {
                long root = Long.parseLong(rootText);
                if (root > 1_000_000_000L) {
                    continue; // its square would exceed 10^18
                }
                long square = root * root;
                if (square >= lo && square <= hi && isPalindrome(square)) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isPalindrome(long x) {
        long reversed = 0;
        for (long rest = x; rest > 0; rest /= 10) {
            reversed = reversed * 10 + rest % 10;
        }
        return reversed == x;
    }
}
