class Solution {
    private static final String[] BELOW_20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight",
        "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen",
        "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty",
        "Ninety"};

    public String numberToWords(int num) {
        return num == 0 ? "Zero" : words(num).trim();
    }

    /** The words for n, each followed by a space; empty for 0. */
    private String words(int n) {
        if (n == 0) {
            return "";
        }
        if (n < 20) {
            return BELOW_20[n] + " ";
        }
        if (n < 100) {
            return TENS[n / 10] + " " + words(n % 10);
        }
        if (n < 1000) {
            return BELOW_20[n / 100] + " Hundred " + words(n % 100);
        }
        if (n < 1_000_000) {
            return words(n / 1000) + "Thousand " + words(n % 1000);
        }
        if (n < 1_000_000_000) {
            return words(n / 1_000_000) + "Million " + words(n % 1_000_000);
        }
        return words(n / 1_000_000_000) + "Billion " + words(n % 1_000_000_000);
    }
}
